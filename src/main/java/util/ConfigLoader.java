package util;

import http.model.arqc.ArqcVerifyRequest;
import http.model.cg.SignCgRequest;
import http.model.pin.PinChangeRequest;
import http.model.pin.PinEncryptRequest;
import http.model.pin.PinTranslateRequest;
import http.model.pin.PinVerifyRequest;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Загрузчик конфигурации из properties-файла.
 */
public class ConfigLoader {

    private final Properties properties = new Properties();
    private final Map<Class<?>, String> endpointMappings = new HashMap<>();

    /**
     * Загружает конфигурацию из properties-файла.
     *
     * @param configFilePath путь к файлу конфигурации
     */
    public ConfigLoader(String configFilePath) {
        try (InputStream input = getClass().getClassLoader().getResourceAsStream(configFilePath)) {
            if (input == null) {
                throw new RuntimeException("Не удалось найти файл " + configFilePath);
            }
            properties.load(input);
        } catch (IOException ex) {
            throw new RuntimeException("Ошибка при загрузке конфигурации", ex);
        }

        // Инициализация маппинга запросов на ключи конфигурации
        initEndpointMappings();
    }

    /**
     * Инициализирует маппинг классов запросов на ключи конфигурации
     */
    private void initEndpointMappings() {
        endpointMappings.put(SignCgRequest.class, "service.cryptogram.sign");
        endpointMappings.put(ArqcVerifyRequest.class, "service.arqc.verify");
        endpointMappings.put(PinChangeRequest.class, "service.pin.change");
        endpointMappings.put(PinEncryptRequest.class, "service.pin.encrypt");
        endpointMappings.put(PinVerifyRequest.class, "service.pin.verify");
        endpointMappings.put(PinTranslateRequest.class, "service.pin.translate");
    }

    /**
     * Возвращает значение свойства по его ключу.
     *
     * @param key Ключ свойства.
     * @return Значение свойства или `null`, если ключ отсутствует.
     */
    public String getProperty(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String environmentKey = key.toUpperCase().replace('.', '_').replace('-', '_');
        String environmentValue = System.getenv(environmentKey);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        return properties.getProperty(key);
    }

    /**
     * Возвращает значение свойства по его ключу или значение по умолчанию.
     *
     * @param key Ключ свойства.
     * @param defaultValue Значение по умолчанию.
     * @return Значение свойства или значение по умолчанию, если ключ отсутствует.
     */
    public String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }

    /**
     * Возвращает базовый URL сервиса.
     */
    public String getBaseUrl() {
        return getProperty("service.root");
    }

    /**
     * Определяет endpoint для соответствующего запроса.
     *
     * @param requestPayload Объект запроса.
     * @return Endpoint для запроса.
     */
    public String getEndpointForRequest(Object requestPayload) {
        // Получаем ключ свойства для данного типа запроса
        String propertyKey = endpointMappings.get(requestPayload.getClass());

        if (propertyKey == null) {
            throw new IllegalArgumentException("Неизвестный тип запроса: " + requestPayload.getClass().getSimpleName());
        }

        // Получаем значение эндпоинта
        String endpoint = getProperty(propertyKey);
        if (endpoint == null) {
            throw new IllegalStateException("Не найдена настройка эндпоинта: " + propertyKey);
        }

        return endpoint;
    }

    /**
     * Копирует свойство в указанный Properties, если оно существует.
     *
     * @param props     Properties, куда копируем свойство
     * @param sourceKey Ключ в этой конфигурации
     * @param targetKey Ключ в Properties
     */
    public void copyToProperties(Properties props, String sourceKey, String targetKey) {
        String value = getProperty(sourceKey);
        if (value != null) {
            props.put(targetKey, value);
        }
    }
}
