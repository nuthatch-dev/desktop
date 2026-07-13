package ru.nuthatch.desktop.core.ui.component.form;

import javafx.beans.binding.Bindings;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.field.validation.ValidationStatus;
import ru.nuthatch.desktop.core.ui.viewmodel.FormViewModel;

@Component
public class DefaultFormContainer implements FormContainer {

    @Override
    public Node build(FormViewModel vm) {

        VBox root = new VBox(10);
        VBox fieldsBox = new VBox(8);

        var form = vm.getForm();

        // ✅ рендер через FormField
        form.fields().forEach(field -> {

            Node input = field.render(vm.editModeProperty());

            Label errorLabel = new Label();

            errorLabel.textProperty().bind(
                    Bindings.createStringBinding(
                            () -> String.join(", ", field.errors()),
                            field.errors()
                    )
            );

            // можно скрывать если нет ошибок
            errorLabel.visibleProperty().bind(
                    Bindings.isNotEmpty(field.errors())
            );

            VBox box = new VBox(4, input, errorLabel);

            box.styleProperty().bind(
                    Bindings.createStringBinding(() -> switch (field.statusProperty().get()) {
                        case VALID -> "";
                        case INVALID -> "-fx-border-color: red;";
                        case PENDING -> "-fx-border-color: orange;";
                    }, field.statusProperty())
            );

            fieldsBox.getChildren().add(box);
        });

        HBox actions = createActions(vm, form);

        root.getChildren().addAll(fieldsBox, actions);

        return root;
    }

    private HBox createActions(FormViewModel vm, FormGroup form) {

        Button edit = new Button("Редактировать");
        Button save = new Button("Сохранить");
        Button cancel = new Button("Отмена");

        edit.setOnAction(e -> vm.setEditMode(true));

        save.setOnAction(e -> {
            vm.save();
            vm.setEditMode(false);
        });

        cancel.setOnAction(e -> {
            vm.reset();
            vm.setEditMode(false);
        });

        // режим
        edit.visibleProperty().bind(vm.editModeProperty().not());
        save.visibleProperty().bind(vm.editModeProperty());
        cancel.visibleProperty().bind(vm.editModeProperty());

        // 🔥 НОВОЕ: блокировка сохранения
        save.disableProperty().bind(
                form.statusProperty().isNotEqualTo(ValidationStatus.VALID)
        );

        return new HBox(8, edit, save, cancel);
    }

}