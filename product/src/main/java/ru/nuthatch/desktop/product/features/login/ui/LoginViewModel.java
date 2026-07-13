package ru.nuthatch.desktop.product.features.login.ui;

import lombok.Setter;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.viewmodel.ViewModel;
import ru.nuthatch.desktop.platform.auth.service.AuthListener;
import ru.nuthatch.desktop.product.features.login.domain.LoginService;

import java.util.function.Consumer;

@Component
@Scope("prototype")
public class LoginViewModel implements ViewModel {

    private final LoginService service;

    @Setter
    private Consumer<String> onAuthUrl;

    public LoginViewModel(LoginService service) {
        this.service = service;
    }

    public void authenticate(Consumer<String> onUrl) {
        service.authenticate(new AuthListener() {
            @Override
            public void onUserCode(String code, String url) {
                onUrl.accept(url);
            }
        });
    }
}
