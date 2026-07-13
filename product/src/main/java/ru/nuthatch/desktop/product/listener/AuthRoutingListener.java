package ru.nuthatch.desktop.product.listener;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.navigation.core.NavigationService;
import ru.nuthatch.desktop.platform.auth.service.AuthSession;
import ru.nuthatch.desktop.product.definition.Routes;

@Component
public class AuthRoutingListener {

    private final NavigationService service;
    private final AuthSession authSession;

    public AuthRoutingListener(NavigationService service,
                               AuthSession authSession) {
        this.service = service;
        this.authSession = authSession;

        authSession.addAuthListener(this::onAuthChanged);
    }

    private void onAuthChanged() {
        if (authSession.isAuthenticated()) {
            service.navigate(Routes.PROJECT_LIST.getPath(), null);
        } else {
            service.navigate(Routes.LOGIN.getPath(), null);
        }
    }
}
