package ru.nuthatch.desktop.core.ui.component.field.validation;

import java.util.concurrent.CompletableFuture;

// TODO: Это пример!!!!
public class UniqueNameValidator implements AsyncValidator<String> {

    @Override
    public CompletableFuture<ValidationResult> validate(String value) {
        return CompletableFuture.supplyAsync(() -> {
            if ("admin".equalsIgnoreCase(value)) {
                return ValidationResult.error("Имя занято");
            }
            return ValidationResult.ok();
        });
    }
}
