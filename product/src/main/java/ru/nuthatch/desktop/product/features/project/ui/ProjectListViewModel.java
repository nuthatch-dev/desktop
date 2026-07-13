package ru.nuthatch.desktop.product.features.project.ui;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.viewmodel.ViewModel;
import ru.nuthatch.desktop.product.features.project.domain.Project;
import ru.nuthatch.desktop.product.features.project.infrastructure.ProjectService;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Component
@Scope("prototype")
public class ProjectListViewModel implements ViewModel {

    private final ProjectService service;

    public ProjectListViewModel(ProjectService service) {
        this.service = service;
    }

    public CompletableFuture<List<Project>> getProjects() {
        return service.getProjects();
    }

    public CompletableFuture<Project> createProject(Project project) {
        return service.createProject(project);
    }

    public CompletableFuture<Void> deleteProject(UUID id) {
        return service.deleteProject(id);
    }
}
