package ru.nuthatch.desktop.product.features.login.domain;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.platform.auth.service.AuthListener;
import ru.nuthatch.desktop.platform.auth.service.standardflow.StandardFlowAuth;

@Component
public class LoginService {

    private final StandardFlowAuth auth;

    public LoginService(StandardFlowAuth auth) {
        this.auth = auth;
    }

    public void authenticate(AuthListener listener) {
        auth.authenticate(listener);
    }
}
