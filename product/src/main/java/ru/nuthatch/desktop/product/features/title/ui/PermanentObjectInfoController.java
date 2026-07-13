package ru.nuthatch.desktop.product.features.title.ui;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.VBox;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.BaseController;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.core.ui.ViewModelAware;
import ru.nuthatch.desktop.core.ui.component.form.FormContainer;
import ru.nuthatch.desktop.product.features.dashboard.context.DashboardContext;

@Component
@Scope("prototype")
public class PermanentObjectInfoController extends BaseController
        implements ContextAware<DashboardContext>, ViewModelAware<PermanentObjectInfoViewModel> {

    private final FormContainer formContainer;

    private DashboardContext context;
    private PermanentObjectInfoViewModel viewModel;

    @FXML
    private VBox container;

    public PermanentObjectInfoController(FormContainer formContainer) {
        this.formContainer = formContainer;
    }

    @Override
    public void setContext(DashboardContext context) {
        this.context = context;
    }

    @Override
    public void setViewModel(PermanentObjectInfoViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void onShow() {

        Node form = formContainer.build(viewModel);
        container.getChildren().setAll(form);
    }
}
