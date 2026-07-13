package ru.nuthatch.desktop.product.definition;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.navigation.route.Route;
import ru.nuthatch.desktop.core.navigation.route.RouteContainer;
import ru.nuthatch.desktop.core.navigation.route.RouteDefinition;
import ru.nuthatch.desktop.product.features.dashboard.ui.DashboardController;
import ru.nuthatch.desktop.product.features.dashboard.ui.DashboardViewModel;
import ru.nuthatch.desktop.product.features.login.ui.LoginController;
import ru.nuthatch.desktop.product.features.login.ui.LoginViewModel;
import ru.nuthatch.desktop.product.features.main.ui.MainController;
import ru.nuthatch.desktop.product.features.main.ui.MainViewModel;
import ru.nuthatch.desktop.product.features.project.ui.ProjectCreateController;
import ru.nuthatch.desktop.product.features.project.ui.ProjectDeleteController;
import ru.nuthatch.desktop.product.features.project.ui.ProjectListController;
import ru.nuthatch.desktop.product.features.project.ui.ProjectListViewModel;
import ru.nuthatch.desktop.product.features.title.ui.*;

@Component
@RouteContainer
public final class Routes {

    private static Route.Builder route(String path) {
        return Route.builder().path(path);
    }

    @RouteDefinition
    public static final Route MAIN = Routes
            .route(ProductView.MAIN.path())
            .controller(MainController.class)
            .viewModel(MainViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.ROOT)
            .build();

    @RouteDefinition
    public static final Route LOGIN = Routes
            .route(ProductView.LOGIN.path())
            .controller(LoginController.class)
            .viewModel(LoginViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.MAIN_CENTER)
            .build();

    // Project

    @RouteDefinition
    public static final Route PROJECT_LIST = Routes
            .route(ProductView.PROJECT_LIST.path())
            .controller(ProjectListController.class)
            .viewModel(ProjectListViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.MAIN_CENTER)
            .build();

    @RouteDefinition
    public static final Route PROJECT_CREATE = Routes
            .route(ProductView.PROJECT_CREATE.path())
            .controller(ProjectCreateController.class)
            .viewModel(ProjectListViewModel.class)
            .cacheable(false)
            .outlet(ProductOutlets.OVERLAY)
            .build();

    @RouteDefinition
    public static final Route PROJECT_DELETE = Routes
            .route(ProductView.PROJECT_DELETE.path())
            .controller(ProjectDeleteController.class)
            .viewModel(null)
            .cacheable(false)
            .outlet(ProductOutlets.OVERLAY)
            .build();

    // Dashboard

    @RouteDefinition
    public static final Route DASHBOARD = Routes
            .route(ProductView.DASHBOARD.path())
            .controller(DashboardController.class)
            .viewModel(DashboardViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.MAIN_CENTER)
            .build();

    @RouteDefinition
    public static final Route OBJECT_TITLE = Routes
            .route(ProductView.OBJECT_TITLE.path())
            .controller(ObjectTitleController.class)
            .viewModel(ObjectTitleViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.DASHBOARD)
            .build();

    @RouteDefinition
    public static final Route PERMANENT_OBJECT_INFO = Routes
            .route(ProductView.PERMANENT_OBJECT_INFO.path())
            .controller(PermanentObjectInfoController.class)
            .viewModel(PermanentObjectInfoViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.PROJECT_TITLE_TABS)
            .build();

    @RouteDefinition
    public static final Route DEVELOPER_INFO = Routes
            .route(ProductView.DEVELOPER_INFO.path())
            .controller(DeveloperInfoController.class)
            .viewModel(DeveloperInfoViewModel.class)
            .cacheable(true)
            .outlet(ProductOutlets.PROJECT_TITLE_TABS)
            .build();
}
