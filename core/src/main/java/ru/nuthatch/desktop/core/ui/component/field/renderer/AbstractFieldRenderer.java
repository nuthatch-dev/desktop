package ru.nuthatch.desktop.core.ui.component.field.renderer;

import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import ru.nuthatch.desktop.core.ui.component.form.FormField;

public abstract class AbstractFieldRenderer<T> implements FieldRenderer<T> {

    protected Node wrap(FormField<T> field, Node input) {
        VBox box = new VBox(4);
        Label label = new Label(field.definition().label());
        box.getChildren().addAll(label, input);
        return box;
    }

    protected void applyEditMode(Control control, FormField<T> field, BooleanProperty editMode) {
        control.disableProperty().bind(
                editMode.not().or(Bindings.createBooleanBinding(() -> !field.definition().editable()))
        );
    }
}