package ru.nuthatch.desktop.platform.connection.model;

public record ConnectionSettingsDto(
        String apiScheme,
        String apiHost,
        int apiPort,

        String authScheme,
        String authHost,
        int authPort,
        String realm,
        String clientId,
        String scope,
        String redirectUri
) {
}
