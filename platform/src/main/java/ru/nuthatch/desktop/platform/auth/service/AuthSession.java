package ru.nuthatch.desktop.platform.auth.service;

import javafx.application.Platform;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import lombok.Getter;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.auth.AuthState;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.util.ArrayList;
import java.util.List;

@Component
@Getter
public class AuthSession {

    private final ObjectProperty<TokenInfo> tokenInfo = new SimpleObjectProperty<>();
    private final ObjectProperty<AuthState> authState = new SimpleObjectProperty<>(AuthState.UNAUTHORIZED);

    private final List<Runnable> authListeners = new ArrayList<>();

    public AuthSession() {
        tokenInfo.addListener((obs, oldVal, newVal) -> {
            if (newVal == null) {
                authState.set(AuthState.UNAUTHORIZED);
            } else {
                authState.set(AuthState.AUTHORIZED);
            }
        });

        authState.addListener((obs, oldVal, newVal) -> {
            if (oldVal != newVal) {
                notifyListeners();
            }
        });
    }

    public void setTokenInfo(TokenInfo tokenInfo) {
        if (Platform.isFxApplicationThread()) {
            this.tokenInfo.set(tokenInfo);
        } else {
            Platform.runLater(() -> this.tokenInfo.set(tokenInfo));
        }
    }

    public boolean isAuthenticated() {
        return this.tokenInfo.get() != null && !this.tokenInfo.get().isExpired();
    }

    public void addAuthListener(Runnable listener) {
        authListeners.add(listener);
    }

    private void notifyListeners() {
        for (Runnable r : authListeners) {
            Platform.runLater(r);
        }
    }

}
