package ru.nuthatch.desktop.product.features.project.domain;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.fxml.FxmlLoader;
import ru.nuthatch.desktop.product.definition.ProductView;
import ru.nuthatch.desktop.product.features.project.ui.ProjectCardController;

@Component
public class ProjectCardFactory {

    private final FxmlLoader loader;

    public ProjectCardFactory(FxmlLoader loader) {
        this.loader = loader;
    }

    public Node create(Project project,
                       Runnable onEdit,
                       Runnable onDelete,
                       Runnable onSelect) {

        try {
            FXMLLoader fxmlLoader = loader.createLoader(ProductView.PROJECT_CARD.path());

            Node node = fxmlLoader.load();

            ProjectCardController controller = fxmlLoader.getController();
            controller.setData(project);
            controller.setHandlers(onEdit, onDelete, onSelect);

            return node;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
