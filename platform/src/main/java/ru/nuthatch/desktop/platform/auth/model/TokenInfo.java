package ru.nuthatch.desktop.platform.auth.model;

import java.util.Set;

public record TokenInfo(
        String accessToken,
        String refreshToken,
        long expiresAt,
        long refreshExpiresAt,
        Set<String> roles,
        Set<String> permissions
) {

    public boolean isExpired() {
        return now() > expiresAt;
    }

    public boolean shouldRefresh() {
        return now() > (expiresAt - 30);
    }

    private long now() {
        return System.currentTimeMillis() / 1000;
    }
}
