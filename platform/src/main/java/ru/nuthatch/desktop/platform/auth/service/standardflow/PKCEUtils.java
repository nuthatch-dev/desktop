package ru.nuthatch.desktop.platform.auth.service.standardflow;

import com.sun.net.httpserver.HttpServer;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.concurrent.CompletableFuture;

public class PKCEUtils {

    public static String generateCodeVerifier() {
        byte[] code = new byte[32];
        new SecureRandom().nextBytes(code);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(code);
    }

    public static String generateCodeChallenge(String codeVerifier) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(codeVerifier.getBytes(StandardCharsets.US_ASCII));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /*
     * Локальный сервер слушает редирект и возвращает code в CompletableFuture.
     */
    public static CompletableFuture<String> listenForCode(String redirectUri) {
        CompletableFuture<String> future = new CompletableFuture<>();

        try {
            URI uri = URI.create(redirectUri);

            int port = uri.getPort() == -1 ? 8085 : uri.getPort();

            String path = uri.getPath();
            if (path == null || path.isBlank()) {
                path = "/callback";
            }
            if (!path.startsWith("/")) {
                path = "/" + path;
            }

            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

            var executor = java.util.concurrent.Executors.newSingleThreadExecutor(r -> {
                Thread t = new Thread(r);
                t.setDaemon(true);
                t.setName("pkce-listener");
                return t;
            });

            server.setExecutor(executor);

            server.createContext(path, exchange -> {
                try (exchange) {
                    String query = exchange.getRequestURI().getQuery();
                    String code = null;

                    if (query != null) {
                        for (String param : query.split("&")) {
                            if (param.startsWith("code=")) {
                                code = param.split("=")[1];
                            }
                        }
                    }

                    String response = "<html><body><h2>Authorization successful</h2></body></html>";
                    exchange.sendResponseHeaders(200, response.length());

                    try (OutputStream os = exchange.getResponseBody()) {
                        os.write(response.getBytes());
                    }

                    future.complete(code);

                } finally {

                    // корректное завершение
                    server.stop(0);
                    executor.shutdownNow();
                }
            });

            server.start();

        } catch (Exception e) {
            future.completeExceptionally(e);
        }

        return future;
    }
}
