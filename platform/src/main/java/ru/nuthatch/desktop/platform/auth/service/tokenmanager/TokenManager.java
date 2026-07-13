package ru.nuthatch.desktop.platform.auth.service.tokenmanager;

import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.util.concurrent.CompletableFuture;

public interface TokenManager {

    TokenInfo getCurrentToken();

    CompletableFuture<TokenInfo> getValidToken();

    CompletableFuture<TokenInfo> refresh();
}
