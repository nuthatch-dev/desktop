package ru.nuthatch.desktop.platform.auth.service.standardflow;

import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfig;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;
import ru.nuthatch.desktop.platform.auth.service.tokenmanager.TokenMapper;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

@Service
public class StandardFlowService {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final TokenMapper tokenMapper;

    public StandardFlowService(TokenMapper tokenMapper) {
        this.tokenMapper = tokenMapper;
    }

    public String buildAuthorizationUrl(AuthConnectionConfig config) {

        String codeVerifier = PKCEUtils.generateCodeVerifier();
        String codeChallenge = PKCEUtils.generateCodeChallenge(codeVerifier);

        config.setCodeVerifier(codeVerifier);

        return config.getBaseUrl() +
                "/realms/" + config.getRealm() +
                "/protocol/openid-connect/auth" +
                "?client_id=" + encode(config.getClientId()) +
                "&response_type=code" +
                "&scope=" + encode(config.getScope()) +
                "&code_challenge=" + codeChallenge +
                "&code_challenge_method=S256" +
                "&redirect_uri=" + encode(config.getRedirectUri());
    }

    public CompletableFuture<TokenInfo> waitForCodeAndExchange(AuthConnectionConfig config) {
        return PKCEUtils.listenForCode(config.getRedirectUri())
                .thenCompose(code -> exchangeCodeForToken(config, code, config.getCodeVerifier()));
    }

    public CompletableFuture<TokenInfo> exchangeCodeForToken(
            AuthConnectionConfig config,
            String code,
            String codeVerifier
    ) {

        String body = "grant_type=authorization_code" +
                "&code=" + encode(code) +
                "&redirect_uri=" + encode(config.getRedirectUri()) +
                "&client_id=" + encode(config.getClientId()) +
                "&code_verifier=" + encode(codeVerifier);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(
                        config.getBaseUrl() +
                                "/realms/" + config.getRealm() +
                                "/protocol/openid-connect/token"
                ))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(resp -> tokenMapper.parseToken(resp.body()));
    }

    private String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8).replace("+", "%20");
    }
}
