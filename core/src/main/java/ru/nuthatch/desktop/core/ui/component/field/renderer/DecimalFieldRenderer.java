package ru.nuthatch.desktop.core.ui.component.field.renderer;

import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.util.StringConverter;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.field.FieldDefinition;
import ru.nuthatch.desktop.core.ui.component.form.FormField;

import java.math.BigDecimal;

@Component
public class DecimalFieldRenderer extends AbstractFieldRenderer<BigDecimal> {

    @Override
    public Node create(FormField<BigDecimal> field, BooleanProperty editMode) {
        TextField textField = new TextField();

        BigDecimal initial = field.definition().property().getValue();

        TextFormatter<BigDecimal> formatter = new TextFormatter<>(
                new StringConverter<>() {
                    @Override
                    public String toString(BigDecimal value) {
                        return value != null ? value.toPlainString() : "";
                    }

                    @Override
                    public BigDecimal fromString(String text) {
                        if (text == null || text.isBlank()) return null;
                        return new BigDecimal(text.replace(",", "."));
                    }
                },
                initial,
                change -> {
                    String newText = change.getControlNewText();
                    return newText.matches("-?\\d*([\\.,]\\d*)?") ? change : null;
                }
        );

        textField.setTextFormatter(formatter);

        Bindings.bindBidirectional(formatter.valueProperty(), field.definition().property());

        applyEditMode(textField, field, editMode);

        return wrap(field, textField);
    }
}
