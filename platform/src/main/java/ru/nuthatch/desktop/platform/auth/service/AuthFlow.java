package ru.nuthatch.desktop.platform.auth.service;

import ru.nuthatch.desktop.platform.auth.model.TokenInfo;

import java.util.concurrent.CompletableFuture;

public interface AuthFlow {

    CompletableFuture<TokenInfo> authenticate(AuthListener listener);
}
