package util;

import com.p6spy.engine.spy.appender.MessageFormattingStrategy;

import static io.qameta.allure.Allure.addAttachment;

/**
 * Форматтер с улучшенным выводом SQL-запросов.
 * Оптимизирован для работы с Slf4JLogger.
 */
public class PrettySqlFormatter implements MessageFormattingStrategy {

    @Override
    public String formatMessage(int connectionId, String now, long elapsed,
                                String category, String prepared, String sql, String url) {
        // Фильтрация пустых и системных запросов
        if (sql == null || sql.trim().isEmpty()) {
            return "";
        }

        // Получаем SQL запрос
        String sqlOnly = sql.trim();

        // Игнорируем commit/rollback и системные запросы
        if (sqlOnly.toLowerCase().startsWith("commit") ||
                sqlOnly.toLowerCase().startsWith("rollback") ||
                sqlOnly.toLowerCase().contains("information_schema")) {
            return ""; // Пустая строка вместо null
        }

        // Определяем тип операции и таблицу для вывода
        String operationType = getOperationType(sqlOnly);
        String tableName = extractTableName(sqlOnly);

        // Формат лога: [тип] [таблица] [время выполнения]
        StringBuilder result = new StringBuilder()
                .append(operationType);

        if (!tableName.isEmpty()) {
            result.append(" [").append(tableName).append("]");
        }

        result.append(" (").append(elapsed).append(" ms):\n")
                .append(formatSql(sqlOnly));

        String attachmentName = operationType + (tableName.isEmpty() ? "" : "[" + tableName + "]");
        addAttachment("SQL: " + attachmentName, "text/sql", result.toString(), ".sql");

        return result.toString();
    }

    /**
     * Определяет тип операции (SELECT, INSERT, UPDATE, DELETE).
     */
    private String getOperationType(String sql) {
        sql = sql.trim().toUpperCase();
        if (sql.startsWith("SELECT")) {
            if (sql.contains("COUNT(")) {
                return "Check exists";
            }
            return "Query";
        } else if (sql.startsWith("INSERT")) {
            return "Insert";
        } else if (sql.startsWith("UPDATE")) {
            return "Update";
        } else if (sql.startsWith("DELETE")) {
            return "Delete";
        }
        return "Query";
    }

    /**
     * Извлекает имя таблицы из SQL-запроса.
     */
    private String extractTableName(String sql) {
        sql = sql.trim();
        String tableName = "";

        try {
            if (sql.toUpperCase().startsWith("INSERT")) {
                // INSERT INTO table_name ...
                tableName = sql.substring(sql.toUpperCase().indexOf("INTO") + 4).trim();
                tableName = tableName.split("\\s+")[0].replace("(", "").trim();
            } else if (sql.toUpperCase().startsWith("UPDATE")) {
                // UPDATE table_name ...
                tableName = sql.substring(6).trim().split("\\s+")[0];
            } else if (sql.toUpperCase().startsWith("DELETE")) {
                // DELETE FROM table_name ...
                tableName = sql.substring(sql.toUpperCase().indexOf("FROM") + 4).trim().split("\\s+")[0];
            } else if (sql.toUpperCase().startsWith("SELECT")) {
                // SELECT ... FROM table_name ...
                int fromIndex = sql.toUpperCase().indexOf("FROM");
                if (fromIndex > 0) {
                    tableName = sql.substring(fromIndex + 4).trim().split("\\s+")[0];
                }
            }
        } catch (Exception e) {
            // В случае ошибки просто возвращаем пустую строку
            return "";
        }

        return tableName;
    }

    /**
     * Форматирует SQL запрос для лучшей читаемости.
     */
    private String formatSql(String sql) {
        // Базовая очистка SQL
        String formatted = sql.trim();
        formatted = formatted.replaceAll("\\s{2,}", " ");

        // Удаление префиксов таблиц
        formatted = formatted.replaceAll("(\\w+\\d+_\\d+\\.|\\w+\\d+\\.|c\\d+_\\d+\\.)\\s*", "");
        formatted = formatted.replaceAll("\\s+c\\d+_\\d+\\s+", " ");

        // Добавляем переносы строк и отступы для лучшей читаемости
        formatted = formatSelect(formatted);
        formatted = formatInsert(formatted);
        formatted = formatUpdate(formatted);
        formatted = formatWhere(formatted);

        return formatted;
    }

    /**
     * Форматирует SELECT запросы
     */
    private String formatSelect(String sql) {
        if (!sql.toUpperCase().startsWith("SELECT")) {
            return sql;
        }

        StringBuilder result = new StringBuilder();
        String upperSql = sql.toUpperCase();

        // Обработка SELECT
        int selectPos = upperSql.indexOf("SELECT");
        int fromPos = upperSql.indexOf("FROM");

        if (selectPos >= 0 && fromPos > selectPos) {
            result.append("SELECT ");

            // Разбиваем список полей по запятым
            String columns = sql.substring(selectPos + 7, fromPos).trim();
            String[] columnList = columns.split(",");

            if (columnList.length > 3) {
                // Если полей много, выводим каждое с новой строки
                result.append("\n  ");
                for (int i = 0; i < columnList.length; i++) {
                    result.append(columnList[i].trim());
                    if (i < columnList.length - 1) {
                        result.append(",\n  ");
                    }
                }
                result.append("\n");
            } else {
                // Если полей мало, оставляем в одну строку
                result.append(columns);
            }

            result.append("\nFROM ");

            // Остальная часть запроса
            String rest = sql.substring(fromPos + 4).trim();

            // Форматируем остальную часть
            String formatted = formatJoins(rest);
            result.append(formatted);

            return result.toString();
        }

        return sql;
    }

    /**
     * Форматирует JOIN в запросе
     */
    private String formatJoins(String sql) {
        String formatted = sql;
        String[] joinKeywords = {"LEFT JOIN", "RIGHT JOIN", "INNER JOIN", "FULL JOIN", "CROSS JOIN", "JOIN"};

        for (String keyword : joinKeywords) {
            formatted = formatted.replaceAll("(?i)\\s+" + keyword + "\\s+", "\n" + keyword + " ");
        }

        return formatted;
    }

    /**
     * Форматирует INSERT запросы
     */
    private String formatInsert(String sql) {
        if (!sql.toUpperCase().startsWith("INSERT")) {
            return sql;
        }

        // Находим позиции ключевых слов
        String upperSql = sql.toUpperCase();
        int intoPos = upperSql.indexOf("INTO");
        int valuesPos = upperSql.indexOf("VALUES");

        if (intoPos < 0 || valuesPos < 0) {
            return sql; // Не стандартный INSERT
        }

        StringBuilder result = new StringBuilder("INSERT INTO ");

        // Имя таблицы и список полей
        String tableAndColumns = sql.substring(intoPos + 4, valuesPos).trim();
        int openParenPos = tableAndColumns.indexOf('(');

        if (openParenPos > 0) {
            // Таблица и список полей
            String tableName = tableAndColumns.substring(0, openParenPos).trim();
            String columns = tableAndColumns.substring(openParenPos);

            result.append(tableName).append(" ");

            // Форматируем список полей
            if (columns.contains(",")) {
                String formattedColumns = formatColumnList(columns);
                result.append(formattedColumns);
            } else {
                result.append(columns);
            }
        } else {
            // Только имя таблицы
            result.append(tableAndColumns);
        }

        // VALUES часть
        result.append("\nVALUES ");

        // Значения
        String values = sql.substring(valuesPos + 6).trim();
        if (values.contains(",")) {
            // Многострочный INSERT или много значений
            String formattedValues = formatValuesList(values);
            result.append(formattedValues);
        } else {
            result.append(values);
        }

        return result.toString();
    }

    /**
     * Форматирует список столбцов (col1, col2, ...)
     */
    private String formatColumnList(String columns) {
        // Удаляем скобки для обработки
        columns = columns.substring(1, columns.length() - 1).trim();
        String[] columnArray = columns.split(",");

        StringBuilder result = new StringBuilder("(\n  ");
        for (int i = 0; i < columnArray.length; i++) {
            result.append(columnArray[i].trim());
            if (i < columnArray.length - 1) {
                result.append(",\n  ");
            }
        }
        result.append("\n)");

        return result.toString();
    }

    /**
     * Форматирует список значений в INSERT
     */
    private String formatValuesList(String values) {
        if (!values.startsWith("(")) {
            return values; // Не стандартный формат VALUES
        }

        // Ищем закрывающую скобку, учитывая вложенность
        int depth = 0;
        int closePos = -1;

        for (int i = 0; i < values.length(); i++) {
            char c = values.charAt(i);
            if (c == '(') depth++;
            else if (c == ')') {
                depth--;
                if (depth == 0) {
                    closePos = i;
                    break;
                }
            }
        }

        if (closePos < 0) {
            return values; // Не удалось разобрать VALUES
        }

        String valuesList = values.substring(1, closePos).trim();
        String[] valueArray = valuesList.split(",");

        StringBuilder result = new StringBuilder("(\n  ");
        for (int i = 0; i < valueArray.length; i++) {
            result.append(valueArray[i].trim());
            if (i < valueArray.length - 1) {
                result.append(",\n  ");
            }
        }
        result.append("\n)");

        // Добавляем остаток запроса, если есть
        if (closePos < values.length() - 1) {
            result.append(values.substring(closePos + 1));
        }

        return result.toString();
    }

    /**
     * Форматирует UPDATE запросы
     */
    private String formatUpdate(String sql) {
        if (!sql.toUpperCase().startsWith("UPDATE")) {
            return sql;
        }

        String upperSql = sql.toUpperCase();
        int setPos = upperSql.indexOf("SET");
        int wherePos = upperSql.indexOf("WHERE");

        if (setPos < 0) {
            return sql; // Не стандартный UPDATE
        }

        StringBuilder result = new StringBuilder("UPDATE ");

        // Имя таблицы
        String tableName = sql.substring(6, setPos).trim();
        result.append(tableName).append("\nSET ");

        // SET часть
        String setClause;
        if (wherePos > 0) {
            setClause = sql.substring(setPos + 3, wherePos).trim();
        } else {
            setClause = sql.substring(setPos + 3).trim();
        }

        // Разбиваем SET на отдельные присваивания
        String[] setItems = setClause.split(",");
        if (setItems.length > 1) {
            for (int i = 0; i < setItems.length; i++) {
                result.append("\n  ").append(setItems[i].trim());
                if (i < setItems.length - 1) {
                    result.append(",");
                }
            }
        } else {
            result.append(setClause);
        }

        // WHERE часть если есть
        if (wherePos > 0) {
            String whereClause = sql.substring(wherePos).trim();
            result.append("\n").append(formatWhere(whereClause));
        }

        return result.toString();
    }

    /**
     * Форматирует WHERE условия
     */
    private String formatWhere(String sql) {
        if (!sql.contains("WHERE") && !sql.startsWith("WHERE")) {
            return sql;
        }

        String result = sql;

        // Добавляем перенос строки перед WHERE если не в начале
        if (!sql.trim().toUpperCase().startsWith("WHERE")) {
            result = result.replaceAll("(?i)\\s+WHERE\\s+", "\nWHERE ");
        }

        // Добавляем отступы для AND и OR
        result = result.replaceAll("(?i)\\s+AND\\s+", "\n  AND ");
        result = result.replaceAll("(?i)\\s+OR\\s+", "\n  OR ");

        return result;
    }
}