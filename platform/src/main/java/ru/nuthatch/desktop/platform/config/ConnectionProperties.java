package ru.nuthatch.desktop.platform.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Set;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "connection")
public class ConnectionProperties {

    private Api api;
    private Auth auth;

    @Getter
    @Setter
    public static class Api {

        private String scheme;
        private String host;
        private int port;
    }

    @Getter
    @Setter
    public static class Auth {

        private String scheme;
        private String host;
        private int port;
        private String realm;
        private String clientId;
        private Set<String> scopeSet;
        private String redirectUri;

        public String scopeString() {
            if (scopeSet != null) {
                return String.join(" ", scopeSet);
            }
            return "";
        }
    }
}
