package ru.nuthatch.desktop.core.ui.component.field.renderer;

import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import ru.nuthatch.desktop.core.ui.component.form.FormField;

public interface FieldRenderer<T> {
    Node create(FormField<T> field, BooleanProperty editMode);
}