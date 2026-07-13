package ru.nuthatch.desktop.platform.connection.model;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import lombok.Getter;

@Getter
public class ConnectionProfile {

    // API
    private final StringProperty apiScheme = new SimpleStringProperty();
    private final StringProperty apiHost = new SimpleStringProperty();
    private final IntegerProperty apiPort = new SimpleIntegerProperty();

    // Auth
    private final StringProperty authScheme = new SimpleStringProperty();
    private final StringProperty authHost = new SimpleStringProperty();
    private final IntegerProperty authPort = new SimpleIntegerProperty();
    private final StringProperty realm = new SimpleStringProperty();
    private final StringProperty clientId = new SimpleStringProperty();
    private final StringProperty scope = new SimpleStringProperty();
    private final StringProperty redirectUri = new SimpleStringProperty();

    public void applyFrom(ConnectionProfile other) {
        apiScheme.set(other.getApiScheme().get());
        apiHost.set(other.getApiHost().get());
        apiPort.set(other.getApiPort().get());

        authScheme.set(other.getAuthScheme().get());
        authHost.set(other.getAuthHost().get());
        authPort.set(other.getAuthPort().get());
        realm.set(other.getRealm().get());
        clientId.set(other.getClientId().get());
        scope.set(other.getScope().get());
        redirectUri.set(other.getRedirectUri().get());
    }
}
