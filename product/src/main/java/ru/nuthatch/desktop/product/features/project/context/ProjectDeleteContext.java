package ru.nuthatch.desktop.product.features.project.context;

import lombok.Getter;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.product.features.project.domain.Project;

import java.util.function.Consumer;

public class ProjectDeleteContext implements BaseContext {

    @Getter
    private final Project project;
    private final Consumer<Project> onResult;

    public ProjectDeleteContext(Project project,
                                Consumer<Project> onResult) {
        this.project = project;
        this.onResult = onResult;
    }

    public void submit(Project project) {
        if (onResult != null) {
            onResult.accept(project);
        }
    }
}
