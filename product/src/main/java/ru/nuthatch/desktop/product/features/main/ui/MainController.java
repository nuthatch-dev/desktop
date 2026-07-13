package ru.nuthatch.desktop.product.features.main.ui;

import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.layout.LayoutManager;
import ru.nuthatch.desktop.core.outlet.StackOutlet;
import ru.nuthatch.desktop.core.ui.*;
import ru.nuthatch.desktop.product.definition.ProductOutlets;
import ru.nuthatch.desktop.product.features.main.context.MainContext;

@Component
@Scope("prototype")
public class MainController extends BaseController
        implements ContextAware<MainContext>, ViewModelAware<MainViewModel> {

    private final LayoutManager layoutManager;

    private MainViewModel viewModel;

    @FXML
    private StackPane centerPane;

    @FXML
    private StackPane bottomPane;

    public MainController(LayoutManager layoutManager) {
        this.layoutManager = layoutManager;
    }

    @Override
    public void setContext(MainContext context) {

    }

    @Override
    public void onShow() {
        initOutlets();
    }

    @Override
    public void setViewModel(MainViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void onHide() {
        layoutManager.unregister(ProductOutlets.MAIN_CENTER.value());
        layoutManager.unregister(ProductOutlets.MAIN_BOTTOM.value());
    }

    private void initOutlets() {
        StackOutlet centerOutlet = new StackOutlet(centerPane, StackOutlet.Mode.SINGLE);
        StackOutlet bottomOutlet = new StackOutlet(bottomPane, StackOutlet.Mode.SINGLE);

        layoutManager.register(ProductOutlets.MAIN_CENTER.value(), centerOutlet);
        layoutManager.register(ProductOutlets.MAIN_BOTTOM.value(), bottomOutlet);
    }

    @FXML
    public void onConnectionSettings() {
        this.viewModel.onConnectionSettings();
    }
}
