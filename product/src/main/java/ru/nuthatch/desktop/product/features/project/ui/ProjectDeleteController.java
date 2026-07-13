package ru.nuthatch.desktop.product.features.project.ui;

import javafx.fxml.FXML;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.dialog.DialogService;
import ru.nuthatch.desktop.core.ui.BaseController;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.product.features.project.context.ProjectDeleteContext;

@Component
@Scope("prototype")
public class ProjectDeleteController extends BaseController implements ContextAware<ProjectDeleteContext> {

    private final DialogService dialogService;

    private ProjectDeleteContext context;

    public ProjectDeleteController(DialogService dialogService) {
        this.dialogService = dialogService;
    }

    @Override
    public void setContext(ProjectDeleteContext context) {
        this.context = context;
    }

    @FXML
    private void onDelete() {
        context.submit(context.getProject());
        close();
    }

    @FXML
    private void onCancel() {
        close();
    }

    private void close() {
        dialogService.close();
    }
}
