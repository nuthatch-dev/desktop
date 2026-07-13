package ru.nuthatch.desktop.core.ui.component.field;

import javafx.beans.property.Property;
import ru.nuthatch.desktop.core.ui.component.field.renderer.FieldRenderer;
import ru.nuthatch.desktop.core.ui.component.field.validation.AsyncValidator;
import ru.nuthatch.desktop.core.ui.component.field.validation.Validator;

public record FieldDefinition<T>(
        String label,
        FieldRenderer<T> renderer,
        Property<T> property,
        boolean editable,
        Validator<T> validator,
        AsyncValidator<T> asyncValidator,
        String placeholder
) {
}