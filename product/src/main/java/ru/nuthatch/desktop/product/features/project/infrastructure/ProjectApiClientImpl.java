package ru.nuthatch.desktop.product.features.project.infrastructure;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.auth.model.ApiConnectionConfig;
import ru.nuthatch.desktop.platform.auth.model.ApiConnectionConfigMapper;
import ru.nuthatch.desktop.platform.connection.model.ConnectionProfileHolder;
import ru.nuthatch.desktop.platform.connection.service.ConnectionSettingsService;
import ru.nuthatch.desktop.platform.httpclient.AuthHttpClient;
import ru.nuthatch.desktop.product.features.project.domain.ConstructionObjectDto;

import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Component
public class ProjectApiClientImpl implements ProjectApiClient {

    private static final String PROJECT_BASE_URL_SUFFIX = "/api/v1/object";

    private final AuthHttpClient httpClient;
    private final ConnectionSettingsService connectionService;
    private final ObjectMapper objectMapper = new ObjectMapper()
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
            .registerModule(new JavaTimeModule());

    public ProjectApiClientImpl(AuthHttpClient httpClient,
                                ConnectionSettingsService connectionService) {
        this.httpClient = httpClient;
        this.connectionService = connectionService;
    }

    @Override
    public CompletableFuture<List<ConstructionObjectDto>> getAll() {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(buildBaseUrl() + "/all"))
                .GET()
                .build();

        return httpClient.send(request)
                .thenApply(this::validate)
                .thenApply(r -> parseList(r.body()));
    }

    @Override
    public CompletableFuture<ConstructionObjectDto> getById(UUID id) {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(buildBaseUrl() + "/" + id))
                .GET()
                .build();

        return httpClient.send(request)
                .thenApply(this::validate)
                .thenApply(r -> parseObject(r.body()));
    }

    @Override
    public CompletableFuture<ConstructionObjectDto> create(ConstructionObjectDto dto) {

        return sendWithBody("POST", buildBaseUrl(), dto);
    }

    @Override
    public CompletableFuture<ConstructionObjectDto> update(UUID id, ConstructionObjectDto dto) {

        return sendWithBody("PUT", buildBaseUrl() + "/" + id, dto);
    }

    @Override
    public CompletableFuture<Void> delete(UUID id) {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(buildBaseUrl() + "/" + id))
                .DELETE()
                .build();

        return httpClient.send(request)
                .thenApply(this::validate)
                .thenApply(r -> null);
    }

    @Override
    public CompletableFuture<List<ConstructionObjectDto>> search(String name) {

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(buildBaseUrl() + "/search?name=" + name))
                .GET()
                .build();

        return httpClient.send(request)
                .thenApply(this::validate)
                .thenApply(r -> parseList(r.body()));
    }

    // =========================
    // 🔧 Helpers
    // =========================

    private CompletableFuture<ConstructionObjectDto> sendWithBody(String method, String url, Object bodyObj) {
        try {
            String body = objectMapper.writeValueAsString(bodyObj);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .method(method, HttpRequest.BodyPublishers.ofString(body))
                    .build();

            return httpClient.send(request)
                    .thenApply(this::validate)
                    .thenApply(r -> parseObject(r.body()));

        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    private HttpResponse<String> validate(HttpResponse<String> response) {
        if (response.statusCode() >= 400) {
            throw new RuntimeException("HTTP " + response.statusCode() + ": " + response.body());
        }
        return response;
    }

    private List<ConstructionObjectDto> parseList(String body) {
        try {
            return objectMapper.readValue(body, new TypeReference<>() {});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private ConstructionObjectDto parseObject(String body) {
        try {
            return objectMapper.readValue(body, ConstructionObjectDto.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private String buildBaseUrl() {
        ApiConnectionConfig config = ApiConnectionConfigMapper.map(connectionService.getProfile());

        return config.getBaseUrl() + PROJECT_BASE_URL_SUFFIX;
    }

}
