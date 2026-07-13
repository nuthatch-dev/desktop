package ru.nuthatch.desktop.product.features.project.domain;

import java.time.LocalDate;
import java.util.UUID;

public record ConstructionObjectDto(
        UUID permanentObjectId,
        String permanentObjectName,
        String stringAddress,
        String projectCharacteristics,
        LocalDate constructionStartDate,
        LocalDate constructionEndDate
) {
}
