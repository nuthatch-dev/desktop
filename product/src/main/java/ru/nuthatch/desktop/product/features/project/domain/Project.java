package ru.nuthatch.desktop.product.features.project.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class Project {

    private UUID id;
    private String name;
    private String address;
    private String characteristics;
    private LocalDate startDate;
    private LocalDate endDate;
}
