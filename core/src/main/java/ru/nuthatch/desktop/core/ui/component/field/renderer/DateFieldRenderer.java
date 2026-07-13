package ru.nuthatch.desktop.core.ui.component.field.renderer;

import javafx.beans.property.BooleanProperty;
import javafx.scene.Node;
import javafx.scene.control.DatePicker;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.form.FormField;

import java.time.LocalDate;

@Component
public class DateFieldRenderer extends AbstractFieldRenderer<LocalDate> {

    @Override
    public Node create(FormField<LocalDate> field, BooleanProperty editMode) {
        DatePicker picker = new DatePicker();

        picker.valueProperty().bindBidirectional(field.definition().property());

        applyEditMode(picker, field, editMode);

        return wrap(field, picker);
    }
}
