package ru.nuthatch.desktop.product.features.dashboard.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.layout.StackPane;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.layout.LayoutManager;
import ru.nuthatch.desktop.core.navigation.core.NavigationService;
import ru.nuthatch.desktop.core.outlet.StackOutlet;
import ru.nuthatch.desktop.core.ui.BaseController;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.core.ui.ViewModelAware;
import ru.nuthatch.desktop.product.definition.ProductOutlets;
import ru.nuthatch.desktop.product.definition.Routes;
import ru.nuthatch.desktop.product.features.dashboard.context.DashboardContext;
import ru.nuthatch.desktop.product.features.project.context.ProjectContextHolder;
import ru.nuthatch.desktop.product.features.project.domain.Project;

@Component
@Scope("prototype")
public class DashboardController extends BaseController
        implements ContextAware<DashboardContext>, ViewModelAware<DashboardViewModel> {

    private final ProjectContextHolder projectContextHolder;
    private final LayoutManager layoutManager;
    private final NavigationService navigationService;

    private DashboardContext context;

    private DashboardViewModel viewModel;

    @FXML
    private Label projectTitle;

    @FXML
    private TabPane tabPane;

    @FXML
    private StackPane dashboardPane;

    public DashboardController(ProjectContextHolder projectContextHolder,
                               LayoutManager layoutManager,
                               NavigationService navigationService) {
        this.projectContextHolder = projectContextHolder;
        this.layoutManager = layoutManager;
        this.navigationService = navigationService;
    }

    @Override
    public void setContext(DashboardContext context) {
        this.context = context;

        Project project = context.getProject();

        projectTitle.setText(project.getName());

        // если нужен глобальный доступ — можно синхронизировать
        projectContextHolder.setCurrentProject(project);
    }

    @Override
    public void setViewModel(DashboardViewModel viewModel) {
        this.viewModel = viewModel;

        initOutlets();
    }

    @Override
    public void onShow() {
//        initOutlets();
    }

    @Override
    public void onHide() {
        layoutManager.unregister(ProductOutlets.DASHBOARD.value());
    }

    private void initOutlets() {
        StackOutlet dashboardOutlet = new StackOutlet(dashboardPane, StackOutlet.Mode.SINGLE);
        layoutManager.register(ProductOutlets.DASHBOARD.value(), dashboardOutlet);
    }

    @FXML
    private void openProjectTitle() {
        navigationService.navigate(Routes.OBJECT_TITLE.getPath(), context);
    }

    @FXML
    private void openSettings() {
//        navigationService.navigate();
    }
}
