package ru.nuthatch.desktop.product.features.title.ui;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.BaseController;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.core.ui.ViewModelAware;
import ru.nuthatch.desktop.product.features.dashboard.context.DashboardContext;

@Component
@Scope("prototype")
public class DeveloperInfoController extends BaseController
        implements ContextAware<DashboardContext>, ViewModelAware<DeveloperInfoViewModel> {

    private DashboardContext context;
    private DeveloperInfoViewModel viewModel;

    @Override
    public void setContext(DashboardContext context) {
        this.context = context;
    }

    @Override
    public void setViewModel(DeveloperInfoViewModel viewModel) {
        this.viewModel = viewModel;
    }
}
