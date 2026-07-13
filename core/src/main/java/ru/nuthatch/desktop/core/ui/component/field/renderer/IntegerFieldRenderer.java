package ru.nuthatch.desktop.core.ui.component.field.renderer;

import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.converter.IntegerStringConverter;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.form.FormField;

@Component
public class IntegerFieldRenderer extends AbstractFieldRenderer<Integer> {

    @Override
    public Node create(FormField<Integer> field, BooleanProperty editMode) {
        TextField textField = new TextField();

        Integer initial = field.definition().property().getValue() != null
                ? field.definition().property().getValue()
                : 0;

        TextFormatter<Integer> formatter = new TextFormatter<>(
                new IntegerStringConverter(),
                initial,
                change -> {
                    String newText = change.getControlNewText();
                    return newText.matches("-?\\d*") ? change : null;
                }
        );

        textField.setTextFormatter(formatter);

        Bindings.bindBidirectional(formatter.valueProperty(), field.definition().property());

        applyEditMode(textField, field, editMode);

        return wrap(field, textField);
    }
}
