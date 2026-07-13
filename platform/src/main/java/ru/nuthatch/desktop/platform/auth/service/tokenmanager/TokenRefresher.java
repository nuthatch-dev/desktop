package ru.nuthatch.desktop.platform.auth.service.tokenmanager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.platform.auth.exception.InvalidGrantException;
import ru.nuthatch.desktop.platform.auth.exception.TemporaryAuthException;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class TokenRefresher {

    private static final Logger log = LoggerFactory.getLogger(TokenRefresher.class);

    private final TokenManager tokenManager;
    private final ScheduledExecutorService scheduler;

    public TokenRefresher(TokenManager tokenManager,
                          ScheduledExecutorService scheduler) {
        this.tokenManager = tokenManager;
        this.scheduler = scheduler;
    }

    public void start() {
        scheduler.scheduleWithFixedDelay(this::tick, 5, 5, TimeUnit.SECONDS);
    }

    private void tick() {
        TokenInfo token = tokenManager.getCurrentToken();

        if (token == null) return;

        if (!token.shouldRefresh()) return;

        tokenManager.refresh()
                .exceptionally(ex -> {
                    Throwable cause = unwrap(ex);

                    if (cause instanceof InvalidGrantException) {
                        log.info("Refresh token invalid → user already logged out");
                        return null;
                    }

                    if (cause instanceof TemporaryAuthException) {
                        log.warn("Temporary auth error during token refresh", cause);
                        return null;
                    }

                    log.error("Unexpected error during token refresh", cause);
                    return null;
                });
    }

    private Throwable unwrap(Throwable ex) {
        if (ex.getCause() != null) {
            return unwrap(ex.getCause());
        }
        return ex;
    }

}
