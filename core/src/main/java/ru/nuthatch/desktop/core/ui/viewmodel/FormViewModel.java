package ru.nuthatch.desktop.core.ui.viewmodel;

import javafx.beans.property.BooleanProperty;
import ru.nuthatch.desktop.core.ui.component.field.FieldDefinition;
import ru.nuthatch.desktop.core.ui.component.form.FormGroup;

import java.util.List;

public interface FormViewModel extends ViewModel {

    FormGroup getForm();

    BooleanProperty editModeProperty();

    default boolean isEditMode() {
        return editModeProperty().get();
    }

    default void setEditMode(boolean value) {
        editModeProperty().set(value);
    }

    BooleanProperty dirtyProperty();

    default boolean isDirty() {
        return dirtyProperty().get();
    }

    List<FieldDefinition<?>> getFields();

    default void save() {}

    default void reset() {}
}
