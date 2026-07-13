package ru.nuthatch.desktop.core.navigation.view;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.exception.ViewLoadException;
import ru.nuthatch.desktop.core.navigation.route.Route;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.core.ui.LifecycleAware;
import ru.nuthatch.desktop.core.ui.ViewModelAware;
import ru.nuthatch.desktop.core.ui.fxml.FxmlLoader;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.core.ui.viewmodel.ViewModel;
import ru.nuthatch.desktop.core.ui.viewmodel.ViewModelFactory;

import java.io.IOException;

@Component
public class ViewFactory {

    private final FxmlLoader fxmlLoader;
    private final ViewModelFactory viewModelFactory;

    public ViewFactory(FxmlLoader fxmlLoader,
                       ViewModelFactory viewModelFactory) {
        this.fxmlLoader = fxmlLoader;
        this.viewModelFactory = viewModelFactory;
    }

    public <C extends BaseContext> ViewInstance<C> load(
            Route route,
            C context
    ) {
        try {
            FXMLLoader loader = fxmlLoader.createLoader(route.getPath());
            Parent root = loader.load();

            Object controller = getController(route, loader);

            injectContext(controller, context);
            injectViewModel(controller, route.getViewModel());
            callOnInit(controller);

            return new ViewInstance<>(root, controller, context);

        } catch (IOException e) {
            throw new ViewLoadException(route.getPath(), e);
        } catch (Exception e) {
            throw new ViewLoadException(route.getPath() + " (инициализация контроллера)", e);
        }
    }

    private Object getController(Route route, FXMLLoader loader) {
        Object controller = loader.getController();

        if (controller == null) {
            throw new IllegalStateException("Контроллер не найден: " + route.getPath());
        }

        if (!route.getController().isInstance(controller)) {
            throw new IllegalStateException(
                    "Контроллер %s не соответствует %s"
                            .formatted(controller.getClass(), route.getController())
            );
        }

        return controller;
    }

    @SuppressWarnings("unchecked")
    private <C extends BaseContext> void injectContext(Object controller, C context) {
        if (context == null) return;

        if (controller instanceof ContextAware<?> ca) {
            ((ContextAware<C>) ca).setContext(context);
        }
    }

    @SuppressWarnings("unchecked")
    private void injectViewModel(
            Object controller,
            Class<? extends ViewModel> vmClass
    ) {
        if (vmClass == null) return;

        if (controller instanceof ViewModelAware<?> va) {
            ViewModel vm = viewModelFactory.create(vmClass);
            ((ViewModelAware<ViewModel>) va).setViewModel(vm);
        }
    }

    private void callOnInit(Object controller) {
        if (controller instanceof LifecycleAware lc) {
            lc.onInit();
        }
    }
}
