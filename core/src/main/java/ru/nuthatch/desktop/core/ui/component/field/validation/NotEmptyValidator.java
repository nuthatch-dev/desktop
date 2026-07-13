package ru.nuthatch.desktop.core.ui.component.field.validation;

public class NotEmptyValidator implements Validator<String> {
    @Override
    public ValidationResult validate(String value) {
        if (value == null || value.isBlank()) {
            return ValidationResult.error("Обязательное поле");
        }
        return ValidationResult.ok();
    }
}
