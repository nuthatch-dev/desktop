package ru.nuthatch.desktop.core.ui.component.field.renderer;

import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.form.FormField;

@Component
public class TextFieldRenderer extends AbstractFieldRenderer<String> {

    @Override
    public Node create(FormField<String> field, BooleanProperty editMode) {
        TextField textField = new TextField();

        textField.textProperty().bindBidirectional(field.definition().property());
        textField.setPromptText(field.definition().placeholder());

        applyEditMode(textField, field, editMode);

        return wrap(field, textField);
    }
}
