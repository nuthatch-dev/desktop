package ru.nuthatch.desktop.platform.auth.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiConnectionConfig {

    private String apiScheme;
    private String apiHost;
    private int apiPort;

    public String getBaseUrl() {
        return apiScheme + "://" + apiHost;
    }
}
