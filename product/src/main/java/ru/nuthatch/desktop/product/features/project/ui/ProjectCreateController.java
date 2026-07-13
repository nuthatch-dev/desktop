package ru.nuthatch.desktop.product.features.project.ui;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.dialog.DialogService;
import ru.nuthatch.desktop.core.ui.BaseController;
import ru.nuthatch.desktop.core.ui.ContextAware;
import ru.nuthatch.desktop.product.features.project.context.ProjectCreateContext;
import ru.nuthatch.desktop.product.features.project.domain.Project;

import java.util.UUID;

@Component
@Scope("prototype")
public class ProjectCreateController extends BaseController implements ContextAware<ProjectCreateContext> {

    private final DialogService dialogService;

    private ProjectCreateContext context;

    @FXML private Label headerLabel;
    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextArea characteristicsField;
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker endDatePicker;
    @FXML private Label errorLabel;

    public ProjectCreateController(DialogService dialogService) {
        this.dialogService = dialogService;
    }

    @Override
    public void setContext(ProjectCreateContext context) {
        this.context = context;

        if (context.isEdit()) {
            headerLabel.setText("Редактировать проект");

            Project p = context.getProject();

            nameField.setText(p.getName());
            addressField.setText(p.getAddress());
            characteristicsField.setText(p.getCharacteristics());
            startDatePicker.setValue(p.getStartDate());
            endDatePicker.setValue(p.getEndDate());
        } else {
            headerLabel.setText("Создать проект");
        }
    }

    @FXML
    private void onCreate() {

        errorLabel.setText("");

        if (!validate()) return;

        UUID id = context.isEdit()
                ? context.getProject().getId()
                : null;

        Project result = new Project(
                id,
                nameField.getText(),
                addressField.getText(),
                characteristicsField.getText(),
                startDatePicker.getValue(),
                endDatePicker.getValue()
        );

        context.submit(result);
        close();
    }

    @FXML
    private void onCancel() {
        close();
    }

    private void close() {
        dialogService.close();
    }

    private boolean validate() {

        if (nameField.getText().isBlank()) {
            errorLabel.setText("Необходимо задать имя проекта");
            return false;
        }

        if (startDatePicker.getValue() == null) {
            errorLabel.setText("Необходимо установить дату начала строительства");
            return false;
        }

        if (endDatePicker.getValue() != null &&
                endDatePicker.getValue().isBefore(startDatePicker.getValue())) {

            errorLabel.setText("Дата окончания может быть только позже даты начала");
            return false;
        }

        return true;
    }
}
