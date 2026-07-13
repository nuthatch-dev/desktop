package ru.nuthatch.desktop.core;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ConfigurableApplicationContext;
import ru.nuthatch.desktop.core.ui.UiBootstrap;
import ru.nuthatch.desktop.core.ui.styles.StylesheetRegistry;
import ru.nuthatch.desktop.core.initializer.AppInitializer;

public abstract class FxApplication extends Application {

    private static final Logger log = LoggerFactory.getLogger(FxApplication.class);

    protected ConfigurableApplicationContext context;

    protected abstract ConfigurableApplicationContext initSpring();

    @Override
    public void init() {
        context = initSpring();
    }

    @Override
    public void start(Stage stage) {
        log.info("Инициализация главного окна");
        showMainWindow(stage);
    }

    private volatile boolean stopping = false;

    @Override
    public void stop() {
        if (stopping) return;
        stopping = true;

        try {
            if (context != null) {
                context.close();
            }
        } catch (Exception e) {
            log.error("Ошибка при закрытии контекста", e);
        } finally {
            Platform.exit();

            // TODO: Удалить после отладки - список висящих процессов при закрытии
            logRunningThreads();

//            System.exit(0);
        }
    }

    private void showMainWindow(Stage stage) {
        try {
            AppInitializer initializer = context.getBean(AppInitializer.class);
            UiBootstrap ui = context.getBean(UiBootstrap.class);

            Parent root = ui.createRoot();

            Scene scene = new Scene(root, 1024, 768);
            scene.getStylesheets().setAll(StylesheetRegistry.all(getClass()));

            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

            initializer.onReady();

        } catch (Exception e) {
            log.error("Ошибка при запуске приложения", e);
            Platform.exit();
        }
    }

    private void logRunningThreads() {
        Thread.getAllStackTraces().forEach((thread, stack) -> {
            if (thread.isAlive() && !thread.isDaemon()) {
                log.warn("Thread still running: {} (daemon={})", thread.getName(), thread.isDaemon());

                for (StackTraceElement el : stack) {
                    log.warn("    at {}", el);
                }
            }
        });
    }


}