package ru.nuthatch.desktop.product.features.project.ui;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.dialog.DialogService;
import ru.nuthatch.desktop.core.navigation.core.NavigationService;
import ru.nuthatch.desktop.core.ui.*;
import ru.nuthatch.desktop.product.definition.Routes;
import ru.nuthatch.desktop.product.features.dashboard.context.DashboardContext;
import ru.nuthatch.desktop.product.features.project.context.ProjectCreateContext;
import ru.nuthatch.desktop.product.features.project.context.ProjectDeleteContext;
import ru.nuthatch.desktop.product.features.project.domain.Project;
import ru.nuthatch.desktop.product.features.project.domain.ProjectCardFactory;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
@Scope("prototype")
public class ProjectListController extends BaseController implements ViewModelAware<ProjectListViewModel> {

    private static final int PAGE_SIZE = 10;

    private final ProjectCardFactory projectCardFactory;
    private final DialogService dialogService;
    private final NavigationService navigationService;

    private ProjectListViewModel viewModel;
    private List<Project> allProjects;

    @FXML
    private Pagination pagination;

    public ProjectListController(ProjectCardFactory projectCardFactory,
                                 DialogService dialogService,
                                 NavigationService navigationService) {
        this.projectCardFactory = projectCardFactory;
        this.dialogService = dialogService;
        this.navigationService = navigationService;
    }

    @FXML
    private void onNewProject() {

        dialogService.open(
                Routes.PROJECT_CREATE.getPath(),
                new ProjectCreateContext(null, project -> {

                    viewModel.createProject(project)
                            .thenRun(this::reloadProjects);
                })
        );
    }

    private CompletableFuture<Void> reloadProjects() {
        return viewModel.getProjects()
                .thenAccept(projects -> {
                    Platform.runLater(() -> {
                        this.allProjects = projects;

                        int pageCount = (int) Math.ceil((double) allProjects.size() / PAGE_SIZE);
                        pagination.setPageCount(pageCount);
                        pagination.setPageFactory(this::createPage);
                    });
                });
    }

    private VBox createPage(int pageIndex) {

        int fromIndex = pageIndex * PAGE_SIZE;
        int toIndex = Math.min(fromIndex + PAGE_SIZE, allProjects.size());

        VBox contentBox = new VBox(8);
        contentBox.setFillWidth(true);

        for (Project project : allProjects.subList(fromIndex, toIndex)) {
            Node card = projectCardFactory.create(
                    project,
                    () -> onEditProject(project),
                    () -> onDeleteProject(project),
                    () -> onProjectSelected(project)
            );
            if (card instanceof Region r) r.setMaxWidth(Double.MAX_VALUE);
            contentBox.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(contentBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(false);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        VBox page = new VBox(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        return page;
    }

    @Override
    public void onInit() {

        pagination.setPageFactory(pageIndex -> new VBox(new Label("Loading...")));

        reloadProjects()
                .exceptionally(ex -> {
                    Platform.runLater(() -> {
                        pagination.setPageFactory(pageIndex ->
                                new VBox(new Label("Failed to load projects")));
                    });
                    return null;
                });
    }

    @Override
    public void setViewModel(ProjectListViewModel viewModel) {
        this.viewModel = viewModel;
    }

    private void onEditProject(Project project) {
        navigationService.navigate(Routes.PROJECT_CREATE.getPath(),
                new ProjectCreateContext(project, result -> {
                    viewModel.createProject(result)
                            .thenRun(this::reloadProjects);
                }));

//        dialogService.open(
//                Routes.PROJECT_CREATE.getPath(),
//                new ProjectCreateContext(project, result -> {
//
//                    viewModel.createProject(result)
//                            .thenRun(this::reloadProjects);
//
//                })
//        );
    }

    private void onDeleteProject(Project project) {
        dialogService.open(Routes.PROJECT_DELETE.getPath(),
                new ProjectDeleteContext(project, result -> {
                    viewModel.deleteProject(result.getId())
                            .thenRun(() -> {
                                allProjects.removeIf(p -> p.getId().equals(result.getId()));
                                Platform.runLater(this::refreshPagination);
                            });
                }));
    }

    private void onProjectSelected(Project project) {
        navigationService.navigate(Routes.DASHBOARD.getPath(), new DashboardContext(project));
    }

    private void refreshPagination() {
        int pageCount = (int) Math.ceil((double) allProjects.size() / PAGE_SIZE);
        pagination.setPageCount(pageCount);
        pagination.setPageFactory(this::createPage);
    }
}
