package ru.nuthatch.desktop.platform.httpclient;

import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.platform.auth.service.tokenmanager.TokenManager;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

@Service
public class AuthHttpClientImpl implements AuthHttpClient {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final TokenManager tokenManager;

    public AuthHttpClientImpl(TokenManager tokenManager) {
        this.tokenManager = tokenManager;
    }

    @Override
    public CompletableFuture<HttpResponse<String>> send(HttpRequest request) {
        return sendWithAuth(request, false);
    }

    private CompletableFuture<HttpResponse<String>> sendWithAuth(HttpRequest request, boolean retry) {

        return tokenManager.getValidToken()
                .thenCompose(token -> {

                    HttpRequest authorizedRequest = withAuthHeader(request, token.accessToken());

                    // TODO: Блок временно для отладки
                    // *******************
                    var resp = httpClient.sendAsync(authorizedRequest, HttpResponse.BodyHandlers.ofString());
                    resp.whenComplete((response, ex) -> {
                        if (ex != null) {
                            System.err.println("Request failed: " + ex.getMessage());
                            ex.printStackTrace();
                        } else {
                            System.out.println("Response status: " + response.statusCode());
                            System.out.println("Response body: " + response.body());
                        }
                    });
                    return resp;
                    // *******************

//                    return httpClient.sendAsync(authorizedRequest, HttpResponse.BodyHandlers.ofString());
                })
                .thenCompose(response -> {

                    if (response.statusCode() != 401) {
                        return CompletableFuture.completedFuture(response);
                    }

                    if (retry) {
                        return CompletableFuture.completedFuture(response);
                    }

                    return tokenManager.refresh()
                            .thenCompose(newToken -> {
                                HttpRequest retryRequest = withAuthHeader(request, newToken.accessToken());
                                return sendWithAuth(retryRequest, true);
                            });
                });
    }

    private HttpRequest withAuthHeader(HttpRequest original, String token) {
        HttpRequest.Builder builder = HttpRequest.newBuilder(original.uri())
                .method(original.method(),
                        original.bodyPublisher().orElse(HttpRequest.BodyPublishers.noBody()));

        // Копируем заголовки по одному, пропуская restricted
        original.headers().map().forEach((key, values) -> {
            for (String value : values) {
                try {
                    builder.header(key, value);
                } catch (IllegalArgumentException ignored) {
                    // пропускаем restricted заголовки
                }
            }
        });

        builder.header("Authorization", "Bearer " + token);

        return builder.timeout(Duration.ofSeconds(10)).build();
    }
}