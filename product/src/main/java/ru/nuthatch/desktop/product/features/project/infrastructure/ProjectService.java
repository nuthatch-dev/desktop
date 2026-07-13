package ru.nuthatch.desktop.product.features.project.infrastructure;

import ru.nuthatch.desktop.product.features.project.domain.Project;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface ProjectService {

    CompletableFuture<List<Project>> getProjects();

    CompletableFuture<Project> getProject(UUID id);

    CompletableFuture<Project> createProject(Project project);

    CompletableFuture<Project> updateProject(Project project);

    CompletableFuture<Void> deleteProject(UUID id);

    CompletableFuture<List<Project>> searchProjects(String name);
}
