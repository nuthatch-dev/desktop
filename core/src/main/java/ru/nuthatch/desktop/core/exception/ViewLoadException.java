package ru.nuthatch.desktop.core.exception;

public class ViewLoadException extends RuntimeException {

    public ViewLoadException(String fxml, Throwable cause) {
        super("Ошибка загрузки view: " + fxml, cause);
    }

}
