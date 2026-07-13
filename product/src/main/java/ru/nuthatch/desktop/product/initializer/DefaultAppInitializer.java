package ru.nuthatch.desktop.product.initializer;

import javafx.application.Platform;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.initializer.AppInitializer;
import ru.nuthatch.desktop.core.navigation.core.NavigationService;
import ru.nuthatch.desktop.product.definition.Routes;

@Component
public class DefaultAppInitializer implements AppInitializer {

    private final NavigationService navigationService;
    private final StartupNavigation startupNavigation;

    public DefaultAppInitializer(NavigationService navigationService,
                                 StartupNavigation startupNavigation) {
        this.navigationService = navigationService;
        this.startupNavigation = startupNavigation;
    }

    @Override
    public void onReady() {

        Platform.runLater(() -> {
            navigationService.navigate(Routes.MAIN.getPath(), null);
        });

        Platform.runLater(startupNavigation::start);
    }
}