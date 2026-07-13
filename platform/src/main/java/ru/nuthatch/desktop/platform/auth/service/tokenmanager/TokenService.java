package ru.nuthatch.desktop.platform.auth.service.tokenmanager;

import ru.nuthatch.desktop.platform.auth.model.AuthConnectionConfig;
import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.util.concurrent.CompletableFuture;

public interface TokenService {

    CompletableFuture<TokenInfo> refresh(AuthConnectionConfig connectionConfig, TokenInfo tokenInfo);
}
