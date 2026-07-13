package ru.nuthatch.desktop.product.features.title.ui;

import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.layout.LayoutManager;
import ru.nuthatch.desktop.core.navigation.core.NavigationService;
import ru.nuthatch.desktop.core.outlet.StackOutlet;
import ru.nuthatch.desktop.core.ui.BaseController;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.core.ui.ViewModelAware;
import ru.nuthatch.desktop.core.ui.component.tab.TabDefinition;
import ru.nuthatch.desktop.product.definition.ProductOutlets;
import ru.nuthatch.desktop.product.definition.Routes;
import ru.nuthatch.desktop.product.features.dashboard.context.DashboardContext;

import java.util.List;

@Component
@Scope("prototype")
public class ObjectTitleController extends BaseController
        implements ContextAware<DashboardContext>, ViewModelAware<ObjectTitleViewModel> {

    private final LayoutManager layoutManager;
    private final NavigationService navigationService;

    private ObjectTitleViewModel viewModel;
    private DashboardContext context;

    private final ToggleGroup tabGroup = new ToggleGroup();
    private List<TabDefinition> tabs;

    @FXML private ToggleButton tabGeneral;
    @FXML private ToggleButton tabDeveloperInfo;

    @FXML
    private StackPane projectTitlePane;

    public ObjectTitleController(LayoutManager layoutManager,
                                 NavigationService navigationService) {
        this.layoutManager = layoutManager;
        this.navigationService = navigationService;
    }

    @Override
    public void setContext(DashboardContext context) {
        this.context = context;
    }

    @Override
    public void setViewModel(ObjectTitleViewModel viewModel) {
        this.viewModel = viewModel;
    }

    @Override
    public void onShow() {
        initOutlets();
        initTabs();
        openDefaultTab();
    }

    @Override
    public void onHide() {
        layoutManager.unregister(ProductOutlets.PROJECT_TITLE_TABS.value());
    }

    private void initOutlets() {
        StackOutlet projectTitleOutlet = new StackOutlet(projectTitlePane, StackOutlet.Mode.SINGLE);
        layoutManager.register(ProductOutlets.PROJECT_TITLE_TABS.value(), projectTitleOutlet);
    }

    private void initTabs() {
        tabs = List.of(
                new TabDefinition(Routes.PERMANENT_OBJECT_INFO.getPath(), tabGeneral),
                new TabDefinition(Routes.DEVELOPER_INFO.getPath(), tabDeveloperInfo)
        );

        tabs.forEach(tab -> tab.button().setToggleGroup(tabGroup));

        tabGroup.selectedToggleProperty().addListener((obs, old, selected) -> {
            if (selected == null) return;

            tabs.stream()
                    .filter(t -> t.button() == selected)
                    .findFirst()
                    .ifPresent(t -> navigationService.navigate(t.route(), context));
        });
    }

    private void openDefaultTab() {
        tabGroup.selectToggle(tabGeneral);
    }
}
