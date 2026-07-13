package ru.nuthatch.desktop.platform.auth.service.tokenmanager;

import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.platform.auth.exception.InvalidGrantException;
import ru.nuthatch.desktop.platform.auth.exception.TemporaryAuthException;
import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfig;
import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfigMapper;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;
import ru.nuthatch.desktop.platform.auth.service.AuthSession;
import ru.nuthatch.desktop.platform.connection.service.ConnectionSettingsService;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class TokenManagerImpl implements TokenManager {

    private final AuthSession authSession;
    private final TokenService tokenService;
    private final ConnectionSettingsService connectionService;
    private final AtomicReference<CompletableFuture<TokenInfo>> refreshInProgress = new AtomicReference<>();

    public TokenManagerImpl(AuthSession authSession,
                            TokenService tokenService,
                            ConnectionSettingsService connectionService) {
        this.authSession = authSession;
        this.tokenService = tokenService;
        this.connectionService = connectionService;
    }

    @Override
    public TokenInfo getCurrentToken() {
        return authSession.getTokenInfo().get();
    }

    @Override
    public CompletableFuture<TokenInfo> getValidToken() {
        TokenInfo token = authSession.getTokenInfo().get();

        if (token == null) {
            return CompletableFuture.failedFuture(
                    new IllegalStateException("Not authenticated")
            );
        }

        if (!token.shouldRefresh()) {
            return CompletableFuture.completedFuture(token);
        }

        return refresh();
    }

    @Override
    public CompletableFuture<TokenInfo> refresh() {
        while (true) {
            CompletableFuture<TokenInfo> existing = refreshInProgress.get();

            if (existing != null) {
                return existing;
            }

            CompletableFuture<TokenInfo> newFuture = new CompletableFuture<>();

            if (refreshInProgress.compareAndSet(null, newFuture)) {

                doRefresh()
                        .whenComplete((result, error) -> {
                            try {
                                if (error != null) {
                                    newFuture.completeExceptionally(error);
                                } else {
                                    newFuture.complete(result);
                                }
                            } finally {
                                refreshInProgress.set(null);
                            }
                        });

                return newFuture;
            }
        }
    }

    private CompletableFuture<TokenInfo> doRefresh() {

        TokenInfo current = authSession.getTokenInfo().get();

        if (current == null || current.refreshToken() == null) {
            authSession.setTokenInfo(null);
            return CompletableFuture.failedFuture(
                    new IllegalStateException("No refresh token")
            );
        }

        AuthConnectionConfig config = AuthConnectionConfigMapper.map(connectionService.getProfile());

        return tokenService.refresh(config, current)
                .thenApply(newToken -> {
                    authSession.setTokenInfo(newToken);
                    return newToken;
                })
                .exceptionally(ex -> {
                    Throwable cause = unwrap(ex);

                    if (isInvalidGrant(cause)) {
                        authSession.setTokenInfo(null);
                        throw new InvalidGrantException("Refresh token invalid", cause);
                    } else {
                        throw new TemporaryAuthException("Temporary auth error", cause);
                    }
                });
    }

    private boolean isInvalidGrant(Throwable ex) {
        // тут лучше завязаться на нормальный HTTP exception если есть
        String message = ex.getMessage();
        return message != null && message.toLowerCase().contains("invalid_grant");
    }

    private Throwable unwrap(Throwable ex) {
        if (ex.getCause() != null && ex instanceof RuntimeException) {
            return unwrap(ex.getCause());
        }
        return ex;
    }
}
