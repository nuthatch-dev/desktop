package ru.nuthatch.desktop.product.features.project.infrastructure;

import ru.nuthatch.desktop.product.features.project.domain.ConstructionObjectDto;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public interface ProjectApiClient {

    CompletableFuture<List<ConstructionObjectDto>> getAll();

    CompletableFuture<ConstructionObjectDto> getById(UUID id);

    CompletableFuture<ConstructionObjectDto> create(ConstructionObjectDto dto);

    CompletableFuture<ConstructionObjectDto> update(UUID id, ConstructionObjectDto dto);

    CompletableFuture<Void> delete(UUID id);

    CompletableFuture<List<ConstructionObjectDto>> search(String name);
}
