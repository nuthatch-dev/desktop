package ru.nuthatch.desktop.platform.connection.model;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.config.ConnectionProperties;

@Component
public class ConnectionProfileHolder {

    private final ConnectionProfile profile;

    public ConnectionProfileHolder() {
        this.profile = new ConnectionProfile();
    }

    public ConnectionProfile get() {
        return profile;
    }

    public String getBaseApiUrl() {
        return profile.getApiScheme() + "://" + profile.getApiHost() + ":" + profile.getApiPort();
    }

}
