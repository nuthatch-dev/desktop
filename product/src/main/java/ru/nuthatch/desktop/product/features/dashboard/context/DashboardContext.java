package ru.nuthatch.desktop.product.features.dashboard.context;

import lombok.Getter;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.product.features.project.domain.Project;

@Getter
public class DashboardContext implements BaseContext {

    private final Project project;

    public DashboardContext(Project project) {
        this.project = project;
    }

}
