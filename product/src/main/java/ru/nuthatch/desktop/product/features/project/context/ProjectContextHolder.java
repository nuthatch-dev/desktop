package ru.nuthatch.desktop.product.features.project.context;

import javafx.application.Platform;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.product.features.project.domain.Project;

@Component
public class ProjectContextHolder {

    private final ObjectProperty<Project> currentProject = new SimpleObjectProperty<>();

    public ObjectProperty<Project> currentProjectProperty() {
        return currentProject;
    }

    public Project getCurrentProject() {
        return currentProject.get();
    }

    public void setCurrentProject(Project project) {

        if (Platform.isFxApplicationThread()) {
            currentProject.set(project);
        } else {
            Platform.runLater(() -> currentProject.set(project));
        }
    }

    public void clean() {
        currentProject.set(null);
    }

    public boolean hasProject() {
        return currentProject.get() != null;
    }
}
