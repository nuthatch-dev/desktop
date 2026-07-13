package ru.nuthatch.desktop.platform.auth.service.tokenmanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfig;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

@Component
public class TokenServiceImpl implements TokenService {

    private static final Logger log = LoggerFactory.getLogger(TokenServiceImpl.class);

    private static final String TOKEN_URL_PATH = "/protocol/openid-connect/token";

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final TokenMapper tokenMapper;

    public TokenServiceImpl(TokenMapper tokenMapper) {
        this.tokenMapper = tokenMapper;
    }

    @Override
    public CompletableFuture<TokenInfo> refresh(AuthConnectionConfig connectionConfig, TokenInfo tokenInfo) {
        String body = "grant_type=refresh_token"
                + "&refresh_token=" + encode(tokenInfo.refreshToken())
                + "&client_id=" + encode(connectionConfig.getClientId());

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(buildTokenUrl(connectionConfig)))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> tokenMapper.parseToken(response.body()));
    }

    private String buildTokenUrl(AuthConnectionConfig config) {
        return buildRealmUrl(config, TOKEN_URL_PATH);
    }

    private String buildRealmUrl(AuthConnectionConfig config, String path) {
        // path должен начинаться с "/" или быть пустым
        if (path == null) {
            path = "";
        } else if (!path.startsWith("/")) {
            path = "/" + path;
        }

        return config.getBaseUrl() + "/realms/" + config.getRealm() + path;
    }

    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
