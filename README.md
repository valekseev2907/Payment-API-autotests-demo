# Payment API Autotests

![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![JUnit 5](https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white)
![OkHttp](https://img.shields.io/badge/HTTP-OkHttp-3F51B5)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Hibernate-4169E1?logo=postgresql&logoColor=white)
![Allure](https://img.shields.io/badge/Reports-Allure-FF6A00)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?logo=apachemaven&logoColor=white)

Портфолио-проект с автотестами REST API платёжного сервиса по спецификации. Он показывает мой подход к организации интеграционных тестов: типизированные модели запросов и ответов, builders для тестовых данных, параметризация негативных сценариев, подготовка состояния в PostgreSQL, проверка JSON Schema и подробные Allure-отчёты.

> Репозиторий обезличен: адреса, доступы, история разработки и исходные данные компании удалены. Целевой API в него не входит, для полного запуска нужен совместимый тестовый стенд.

## Что демонстрирует проект

- 62 обычных и параметризованных сценария для операций с PIN и платёжными криптограммами;
- позитивные, негативные и граничные проверки полей запросов;
- разделение тестового фреймворка на HTTP-, DB- и test-слои;
- автоматическую подготовку и очистку данных через `@BeforeAll` / `@AfterAll`;
- проверку HTTP-кода, бизнес-ошибки, тела ответа и JSON Schema;
- OAuth2 Client Credentials с кешированием токена и повтором запроса после `401`;
- логирование HTTP/SQL и шаги Allure без вывода секретов в репозиторий.

## Технологии

| Задача | Инструмент |
|---|---|
| Язык и сборка | Java 17, Maven |
| Тестовый раннер | JUnit 5, Parameterized Tests |
| HTTP | OkHttp 4, Jackson |
| База данных | PostgreSQL, Hibernate 6, HikariCP |
| Контракты | JSON Schema |
| Отчётность | Allure, AspectJ |
| Логи | SLF4J, Logback, P6Spy |

## Как устроены тесты

```text
src/
├── main/java/
│   ├── http/
│   │   ├── builder/       # валидные запросы по умолчанию
│   │   ├── client/        # HTTP, заголовки, OAuth2, разбор ответов
│   │   └── model/         # DTO запросов и ответов
│   ├── db/
│   │   ├── entity/        # Hibernate-сущности
│   │   ├── repository/    # запросы и транзакции
│   │   └── service/       # операции с тестовыми данными
│   └── util/              # конфигурация и фасады HTTP/DB
├── main/resources/
│   └── schemas/           # JSON Schema контрактов
└── test/java/
    ├── config/provider/   # наборы аргументов для boundary testing
    ├── spec/              # тесты, сгруппированные по API-операциям
    └── util/              # переиспользуемые тестовые проверки
```

Тест начинается с builder, который создаёт полностью валидный запрос. В конкретном сценарии меняется только исследуемое поле. Так подготовка данных не заслоняет смысл проверки и при изменении контракта достаточно обновить один builder.

```java
PinVerifyRequest request = PinVerifyRequestBuilder.create();
request.setCryptType(cryptType);

ErrorResponse response = httpManager.verifyPinError(request);

ResponseValidator.validateErrorResponse(ERR_BAD_REQUEST, response);
ResponseValidator.validateJsonSchema(ERROR_RESPONSE_SCHEMA, response);
```

Граничные значения вынесены в `ArgumentsProvider`. Один тестовый метод последовательно проверяет пустые значения, длину, алфавит, пробелы и допустимые границы. Ожидаемые бизнес-ошибки описаны enum-значениями, поэтому в тестах нет разрозненных кодов и текстов.

Перед набором тестов `BaseTest` создаёт необходимые записи через service/repository слой, а после выполнения удаляет их. HTTP- и DB-детали скрыты за `HttpManager` и `DbManager`: спецификация остаётся короткой и читается как сценарий.

## Конфигурация

В репозитории находятся только безопасные локальные значения. Приоритет конфигурации:

1. Java system property, например `-Dservice.root=...`;
2. переменная окружения, например `SERVICE_ROOT`;
3. значение из `application.properties`.

Основные параметры перечислены в [`.env.example`](.env.example). OAuth2 необязателен: если три параметра авторизации пусты, клиент не добавляет Bearer-токен.

| Переменная | Назначение |
|---|---|
| `SERVICE_ROOT` | базовый URL API |
| `AUTH_TOKEN_URL` | OAuth2 token endpoint |
| `AUTH_CLIENT_ID` | идентификатор клиента |
| `AUTH_CLIENT_SECRET` | секрет клиента |
| `DB_JDBC_URL` | JDBC URL PostgreSQL |
| `DB_JDBC_USERNAME` | пользователь БД |
| `DB_JDBC_PASSWORD` | пароль БД |

## Запуск

Требования: JDK 17+, Maven 3.9+, доступный API и PostgreSQL с ожидаемой демонстрационной схемой.

```bash
mvn clean test
```

Запуск отдельной спецификации:

```bash
mvn -Dtest=PinVerifySpecTests test
```

Сформировать и открыть Allure-отчёт:

```bash
mvn allure:serve
```

Результаты тестов создаются в `target/allure-results`, логи — в `logs/`; обе директории исключены из Git.

## Принципы, которых я придерживаюсь

- один тест проверяет одну понятную гипотезу;
- валидный объект создаётся централизованно, сценарий меняет только нужное поле;
- тестовые данные детерминированы и очищаются независимо от результата проверки;
- транспорт, сериализация и SQL не смешиваются с тестовой спецификацией;
- технические и бизнес-проверки переиспользуются;
- секреты поступают из окружения и никогда не коммитятся;
- отчёт должен объяснять падение без повторного локального запуска.

## Ограничения демоверсии

Исходный production-сервис, схема БД и инфраструктура намеренно не публикуются. Репозиторий предназначен для ревью структуры и стиля автотестов; после подключения совместимого стенда он работает как интеграционный test suite.
