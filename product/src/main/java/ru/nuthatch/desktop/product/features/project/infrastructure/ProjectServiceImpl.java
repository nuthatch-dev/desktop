package ru.nuthatch.desktop.product.features.project.infrastructure;

import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.product.features.project.domain.ConstructionObjectDto;
import ru.nuthatch.desktop.product.features.project.domain.Project;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectApiClient api;

    public ProjectServiceImpl(ProjectApiClient api) {
        this.api = api;
    }

    @Override
    public CompletableFuture<List<Project>> getProjects() {
        return api.getAll()
                .thenApply(list -> list.stream()
                        .map(this::fromDto)
                        .toList());
    }

    @Override
    public CompletableFuture<Project> getProject(UUID id) {
        return api.getById(id)
                .thenApply(this::fromDto);
    }

    @Override
    public CompletableFuture<Project> createProject(Project project) {
        return api.create(toDto(project))
                .thenApply(this::fromDto);
    }

    @Override
    public CompletableFuture<Project> updateProject(Project project) {
        return api.update(project.getId(), toDto(project))
                .thenApply(this::fromDto);
    }

    @Override
    public CompletableFuture<Void> deleteProject(UUID id) {
        return api.delete(id);
    }

    @Override
    public CompletableFuture<List<Project>> searchProjects(String name) {
        return api.search(name)
                .thenApply(list -> list.stream()
                        .map(this::fromDto)
                        .toList());
    }

    // mapping
    private Project fromDto(ConstructionObjectDto dto) {
        return new Project(
                dto.permanentObjectId(),
                dto.permanentObjectName(),
                dto.stringAddress(),
                dto.projectCharacteristics(),
                dto.constructionStartDate(),
                dto.constructionEndDate()
        );
    }

    private ConstructionObjectDto toDto(Project project) {
        return new ConstructionObjectDto(
                project.getId(),
                project.getName(),
                project.getAddress(),
                project.getCharacteristics(),
                project.getStartDate(),
                project.getEndDate()
        );
    }
}
