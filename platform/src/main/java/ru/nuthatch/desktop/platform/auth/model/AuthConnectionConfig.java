package ru.nuthatch.desktop.platform.auth.model;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthConnectionConfig {

    private String authScheme;
    private String authHost;
    private int authPort;
    private String realm;
    private String clientId;
    private String scope;
    private String redirectUri;

    // runtime
    private String codeVerifier;

    public String getBaseUrl() {
        return authScheme + "://" + authHost;
    }
}
