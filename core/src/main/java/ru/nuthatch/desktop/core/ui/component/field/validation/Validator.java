package ru.nuthatch.desktop.core.ui.component.field.validation;

public interface Validator<T> {
    ValidationResult validate(T value);
}
