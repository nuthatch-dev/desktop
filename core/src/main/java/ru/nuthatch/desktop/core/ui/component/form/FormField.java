package ru.nuthatch.desktop.core.ui.component.form;

import javafx.application.Platform;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import ru.nuthatch.desktop.core.ui.component.field.FieldDefinition;
import ru.nuthatch.desktop.core.ui.component.field.renderer.FieldRenderer;
import ru.nuthatch.desktop.core.ui.component.field.validation.ValidationResult;
import ru.nuthatch.desktop.core.ui.component.field.validation.ValidationStatus;

public class FormField<T> {

    private final FieldDefinition<T> def;

    private final ObservableList<String> errors = FXCollections.observableArrayList();
    private final ObjectProperty<ValidationStatus> status = new SimpleObjectProperty<>(ValidationStatus.VALID);

    private final BooleanProperty touched = new SimpleBooleanProperty(false);

    public FormField(FieldDefinition<T> def) {
        this.def = def;

        initValidation();
    }

    private void initValidation() {
        def.property().addListener((obs, oldVal, newVal) -> {
            touched.set(true);
            validate(newVal);
        });
    }

    private void validate(T value) {
        errors.clear();

        // sync
        if (def.validator() != null) {
            ValidationResult result = def.validator().validate(value);
            if (!result.isValid()) {
                errors.addAll(result.getErrors());
                status.set(ValidationStatus.INVALID);
                return;
            }
        }

        // async
        if (def.asyncValidator() != null) {
            status.set(ValidationStatus.PENDING);

            def.asyncValidator().validate(value)
                    .thenAccept(result -> {
                        Platform.runLater(() -> {
                            errors.clear();
                            errors.addAll(result.getErrors());
                            status.set(result.isValid()
                                    ? ValidationStatus.VALID
                                    : ValidationStatus.INVALID);
                        });
                    });

            return;
        }

        status.set(ValidationStatus.VALID);
    }

    public Property<T> property() {
        return def.property();
    }

    public ObservableList<String> errors() {
        return errors;
    }

    public ObjectProperty<ValidationStatus> statusProperty() {
        return status;
    }

    public BooleanProperty touchedProperty() {
        return touched;
    }

    public FieldDefinition<T> definition() {
        return def;
    }

    @SuppressWarnings("unchecked")
    public Node render(BooleanProperty editMode) {
        return ((FieldRenderer<T>) definition().renderer())
                .create(this, editMode);
    }
}
