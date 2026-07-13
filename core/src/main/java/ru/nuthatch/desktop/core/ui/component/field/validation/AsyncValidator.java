package ru.nuthatch.desktop.core.ui.component.field.validation;

import java.util.concurrent.CompletableFuture;

public interface AsyncValidator<T> {
    CompletableFuture<ValidationResult> validate(T value);
}