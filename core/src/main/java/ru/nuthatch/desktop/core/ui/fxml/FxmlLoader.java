package ru.nuthatch.desktop.core.ui.fxml;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;

@Component
public class FxmlLoader {

    private final ApplicationContext context;

    public FxmlLoader(ApplicationContext context) {
        this.context = context;
    }

    // TODO: Обработать exception?
    public Parent load(String fxmlPath) throws IOException {
        return createLoader(fxmlPath).load();
    }

    public FXMLLoader createLoader(String fxmlPath) {
        URL resource = Thread.currentThread()
                .getContextClassLoader()
                .getResource(fxmlPath.startsWith("/") ? fxmlPath.substring(1) : fxmlPath);

        if (resource == null) {
            throw new IllegalArgumentException("FXML не найден: " + fxmlPath);
        }

        FXMLLoader loader = new FXMLLoader(resource);
        loader.setControllerFactory(context::getBean);

        return loader;
    }

}
