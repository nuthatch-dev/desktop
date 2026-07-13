package ru.nuthatch.desktop.product.features.project.context;

import lombok.Getter;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.product.features.project.domain.Project;

import java.util.function.Consumer;

public class ProjectCreateContext implements BaseContext {

    @Getter
    private final Project project;
    private final Consumer<Project> onResult;

    public ProjectCreateContext(Project project,
                                Consumer<Project> onResult) {
        this.project = project;
        this.onResult = onResult;
    }

    public boolean isEdit() {
        return project != null;
    }

    public void submit(Project project) {
        if (onResult != null) {
            onResult.accept(project);
        }
    }
}
