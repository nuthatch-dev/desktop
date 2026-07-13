package ru.nuthatch.desktop.platform.auth.model;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.connection.model.ConnectionProfile;

@Component
public class AuthConnectionConfigMapper {

    public static AuthConnectionConfig map(ConnectionProfile profile) {

        AuthConnectionConfig config = new AuthConnectionConfig();

        config.setAuthScheme(profile.getAuthScheme().get());
        config.setAuthHost(profile.getAuthHost().get());
        config.setAuthPort(profile.getAuthPort().get());
        config.setRealm(profile.getRealm().get());
        config.setScope(profile.getScope().get());
        config.setClientId(profile.getClientId().get());
        config.setRedirectUri(profile.getRedirectUri().get());

        return config;
    }
}
