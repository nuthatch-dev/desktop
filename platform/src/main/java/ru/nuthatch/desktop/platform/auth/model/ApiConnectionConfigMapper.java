package ru.nuthatch.desktop.platform.auth.model;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.connection.model.ConnectionProfile;

@Component
public class ApiConnectionConfigMapper {

    public static ApiConnectionConfig map(ConnectionProfile profile) {

        ApiConnectionConfig config = new ApiConnectionConfig();

        config.setApiScheme(profile.getApiScheme().get());
        config.setApiHost(profile.getApiHost().get());
        config.setApiPort(profile.getApiPort().get());

        return config;
    }
}
