package ru.nuthatch.desktop.core.ui.component.field.validation;

import lombok.Getter;

import java.util.List;

@Getter
public class ValidationResult {

    private final List<String> errors;

    private ValidationResult(List<String> errors) {
        this.errors = errors;
    }

    public static ValidationResult ok() {
        return new ValidationResult(List.of());
    }

    public static ValidationResult error(String error) {
        return new ValidationResult(List.of(error));
    }

    public static ValidationResult of(List<String> errors) {
        return new ValidationResult(errors);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

}