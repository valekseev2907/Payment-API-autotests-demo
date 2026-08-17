package http.client;

import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.util.*;

/**
 * Перехватчик для управления HTTP-заголовками в запросах.
 */
public class HeaderInterceptor implements Interceptor {

    private final Set<String> headersToRemove = new HashSet<>();
    private final Map<String, String> customHeaders = new HashMap<>();

    /**
     * Добавляет заголовок в список для удаления.
     */
    public void removeHeader(String headerName) {
        headersToRemove.add(headerName);
        customHeaders.remove(headerName);
    }

    /**
     * Добавляет пользовательский заголовок.
     */
    public void addHeader(String headerName, String headerValue) {
        customHeaders.put(headerName, headerValue);
        headersToRemove.remove(headerName);
    }

    /**
     * Сбрасывает настройки перехватчика.
     */
    public void reset() {
        headersToRemove.clear();
        customHeaders.clear();
    }

    @NotNull
    @Override
    public Response intercept(@NotNull Chain chain) throws IOException {
        Request originalRequest = chain.request();

        // Если ничего не меняем, просто пропускаем запрос дальше
        if (headersToRemove.isEmpty() && customHeaders.isEmpty()) {
            return chain.proceed(originalRequest);
        }

        // Создаем новый набор заголовков
        Headers.Builder headersBuilder = new Headers.Builder();

        // Копируем заголовки из оригинального запроса, кроме тех, что нужно удалить
        originalRequest.headers().names().stream()
                .filter(name -> !headersToRemove.contains(name))
                .forEach(name -> headersBuilder.add(name, Objects.requireNonNull(originalRequest.header(name))));

        // Добавляем пользовательские заголовки
        customHeaders.forEach(headersBuilder::add);

        // Создаем новый запрос с обновленными заголовками
        Request newRequest = originalRequest.newBuilder()
                .headers(headersBuilder.build())
                .build();

        return chain.proceed(newRequest);
    }
}