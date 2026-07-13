package ru.nuthatch.desktop.product.features.project.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.product.features.project.domain.Project;

import java.time.format.DateTimeFormatter;

@Component
@Scope("prototype")
public class ProjectCardController {

    @FXML
    private HBox rootPane;
    @FXML
    private VBox contentBox;
    @FXML
    private VBox actionsBox;
    @FXML
    private Label nameLabel;
    @FXML
    private Label addressLabel;
    @FXML
    private Label characteristicsLabel;
    @FXML
    private Label startDateLabel;
    @FXML
    private Label endDateLabel;
    @FXML
    private Button editBtn;
    @FXML
    private Button deleteBtn;

    private Runnable onEdit;
    private Runnable onDelete;
    private Runnable onSelect;

    @FXML
    private void initialize() {

        // opacity: layout не меняется, кнопки просто появляются/исчезают
        rootPane.hoverProperty().addListener((obs, oldVal, hovered) ->
                actionsBox.setOpacity(hovered ? 1.0 : 0.0));

        contentBox.setOnMouseClicked(e -> {
            if (e.getClickCount() == 2) {
                if (onEdit != null) {
                    onEdit.run();
                }
            } else if (onSelect != null) {
                onSelect.run();
            }
        });

        editBtn.setOnAction(e -> {
            e.consume();
            if (onEdit != null) {
                onEdit.run();
            }
        });

        deleteBtn.setOnAction(e -> {
            e.consume();
            if (onDelete != null) {
                onDelete.run();
            }
        });
    }

    public void setData(Project project) {
        nameLabel.setText(project.getName());
        addressLabel.setText("Адрес: " + project.getAddress());
        characteristicsLabel.setText("Характеристика: " + project.getCharacteristics());
        startDateLabel.setText("Начало: " +
                project.getStartDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
        endDateLabel.setText("Окончание: " +
                project.getEndDate().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));
    }

    public void setHandlers(Runnable onEdit, Runnable onDelete, Runnable onSelect) {
        this.onEdit = onEdit;
        this.onDelete = onDelete;
        this.onSelect = onSelect;
    }
}
