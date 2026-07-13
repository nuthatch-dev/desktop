package ru.nuthatch.desktop.platform.httpclient;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public interface AuthHttpClient {

    CompletableFuture<HttpResponse<String>> send(HttpRequest request);
}
