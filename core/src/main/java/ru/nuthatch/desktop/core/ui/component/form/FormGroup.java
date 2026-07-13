package ru.nuthatch.desktop.core.ui.component.form;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import ru.nuthatch.desktop.core.ui.component.field.validation.ValidationStatus;

import java.util.List;

public class FormGroup {

    private final List<FormField<?>> fields;

    private final ObjectProperty<ValidationStatus> status = new SimpleObjectProperty<>(ValidationStatus.VALID);
    private final BooleanProperty dirty = new SimpleBooleanProperty(false);

    public FormGroup(List<FormField<?>> fields) {
        this.fields = fields;

        init();
    }

    private void init() {
        fields.forEach(f -> {
            f.property().addListener((obs, o, n) -> updateDirty());
            f.statusProperty().addListener((obs, o, n) -> updateStatus());
        });

        updateStatus();
    }

    private void updateDirty() {
        dirty.set(true);
    }

    private void updateStatus() {
        boolean hasPending = fields.stream()
                .anyMatch(f -> f.statusProperty().get() == ValidationStatus.PENDING);

        if (hasPending) {
            status.set(ValidationStatus.PENDING);
            return;
        }

        boolean hasInvalid = fields.stream()
                .anyMatch(f -> f.statusProperty().get() == ValidationStatus.INVALID);

        status.set(hasInvalid
                ? ValidationStatus.INVALID
                : ValidationStatus.VALID);
    }

    public List<FormField<?>> fields() {
        return fields;
    }

    public ObjectProperty<ValidationStatus> statusProperty() {
        return status;
    }

    public BooleanProperty dirtyProperty() {
        return dirty;
    }
}
