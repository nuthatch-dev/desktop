package ru.nuthatch.desktop.product.definition;

public enum ProductView {

    MAIN("main/main.fxml"),
    LOGIN("login/login.fxml"),

    PROJECT_LIST("project/project_list.fxml"),
    PROJECT_CARD("project/components/project_card.fxml"),
    PROJECT_CREATE("project/project_create.fxml"),
    PROJECT_DELETE("project/project_delete.fxml"),

    DASHBOARD("dashboard/dashboard.fxml"),

    OBJECT_TITLE("title/object_title.fxml"),
    PERMANENT_OBJECT_INFO("title/permanent_object_info.fxml"),
    DEVELOPER_INFO("title/developer_info.fxml");

    private static final String BASE = "/ru/nuthatch/desktop/product/features/";
    private final String fileName;

    ProductView(String fileName) {
        this.fileName = fileName;
    }

    public String path() {
        return BASE + fileName;
    }
}
