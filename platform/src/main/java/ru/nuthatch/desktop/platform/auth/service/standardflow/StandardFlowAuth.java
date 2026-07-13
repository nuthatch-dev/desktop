package ru.nuthatch.desktop.platform.auth.service.standardflow;

import javafx.application.Platform;
import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfig;
import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfigMapper;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;
import ru.nuthatch.desktop.platform.auth.service.AuthFlow;
import ru.nuthatch.desktop.platform.auth.service.AuthListener;
import ru.nuthatch.desktop.platform.auth.service.AuthSession;
import ru.nuthatch.desktop.platform.auth.service.tokenmanager.TokenRefresher;
import ru.nuthatch.desktop.platform.connection.service.ConnectionSettingsService;

import java.util.concurrent.CompletableFuture;

@Service
public class StandardFlowAuth implements AuthFlow {

    private final StandardFlowService standardFlowService;
    private final ConnectionSettingsService connectionService;
    private final AuthSession authSession;
    private final TokenRefresher tokenRefresher;

    public StandardFlowAuth(StandardFlowService standardFlowService,
                            ConnectionSettingsService connectionService,
                            AuthSession authSession,
                            TokenRefresher tokenRefresher) {
        this.standardFlowService = standardFlowService;
        this.connectionService = connectionService;
        this.authSession = authSession;
        this.tokenRefresher = tokenRefresher;
    }

    @Override
    public CompletableFuture<TokenInfo> authenticate(AuthListener listener) {

        AuthConnectionConfig config = AuthConnectionConfigMapper.map(connectionService.getProfile());

        // уведомляем UI открыть браузер
        String authUrl = standardFlowService.buildAuthorizationUrl(config);
        Platform.runLater(() -> listener.onUserCode("", authUrl));

        CompletableFuture<TokenInfo> future = standardFlowService.waitForCodeAndExchange(config);

        return future.thenApply(tokenInfo -> {
            authSession.setTokenInfo(tokenInfo);
            tokenRefresher.start();
            return tokenInfo;
        });
    }
}
