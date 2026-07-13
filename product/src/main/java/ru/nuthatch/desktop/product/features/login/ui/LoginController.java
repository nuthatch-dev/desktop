package ru.nuthatch.desktop.product.features.login.ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.*;
import ru.nuthatch.desktop.product.features.login.context.LoginContext;

import java.awt.*;
import java.net.URI;

@Component
@Scope("prototype")
public class LoginController extends BaseController
        implements ContextAware<LoginContext>, ViewModelAware<LoginViewModel> {

    private LoginViewModel viewModel;

    @FXML
    private Button loginButton;

    @FXML
    private Label statusLabel;

    @FXML
    private Hyperlink loginLink;

    @Override
    public void setContext(LoginContext context) {
    }

    @Override
    public void setViewModel(LoginViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @FXML
    private void onLoginClicked() {
        statusLabel.setText("Открываем браузер...");

        viewModel.authenticate(url -> {
            boolean success = tryOpenBrowser(url);

            if (!success) {
                Platform.runLater(() -> {
                    statusLabel.setText("Не удалось открыть браузер. Откройте вручную:");
                    loginLink.setVisible(true);
                    loginLink.setText(url);
                    loginLink.setOnAction(e -> tryOpenBrowser(url));
                });
            } else {
                Platform.runLater(() -> {
                    statusLabel.setText("Браузер открыт. Ожидаем авторизацию...");
                });
            }
        });
    }

    private boolean tryOpenBrowser(String url) {
        try {
            if (!GraphicsEnvironment.isHeadless() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(URI.create(url));
                return true;
            }

            new ProcessBuilder("xdg-open", url).start();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
