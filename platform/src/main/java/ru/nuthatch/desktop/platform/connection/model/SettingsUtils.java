package ru.nuthatch.desktop.platform.connection.model;

import ru.nuthatch.desktop.platform.config.ConnectionProperties;

public class SettingsUtils {

    public static ConnectionSettingsDto toDto(ConnectionProfile profile) {

        return new ConnectionSettingsDto(
                profile.getApiScheme().get(),
                profile.getApiHost().get(),
                profile.getApiPort().get(),

                profile.getAuthScheme().get(),
                profile.getAuthHost().get(),
                profile.getAuthPort().get(),
                profile.getRealm().get(),
                profile.getClientId().get(),
                profile.getScope().get(),
                profile.getRedirectUri().get()
        );
    }

    public static void apply(ConnectionProfile profile,
                             ConnectionSettingsDto dto) {
        profile.getApiScheme().set(dto.apiScheme());
        profile.getApiHost().set(dto.apiHost());
        profile.getApiPort().set(dto.apiPort());

        profile.getAuthScheme().set(dto.authScheme());
        profile.getAuthHost().set(dto.authHost());
        profile.getAuthPort().set(dto.authPort());
        profile.getRealm().set(dto.realm());
        profile.getClientId().set(dto.clientId());
        profile.getScope().set(dto.scope());
        profile.getRedirectUri().set(dto.redirectUri());
    }

    public static ConnectionSettingsDto getDefaultSettings(ConnectionProperties properties) {

        return new ConnectionSettingsDto(
                properties.getApi().getScheme(),
                properties.getApi().getHost(),
                properties.getApi().getPort(),

                properties.getAuth().getScheme(),
                properties.getAuth().getHost(),
                properties.getAuth().getPort(),
                properties.getAuth().getRealm(),
                properties.getAuth().getClientId(),
                properties.getAuth().scopeString(),
                properties.getAuth().getRedirectUri()
        );
    }
}

