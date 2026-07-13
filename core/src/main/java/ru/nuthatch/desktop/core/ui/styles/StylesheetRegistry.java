package ru.nuthatch.desktop.core.ui.styles;

import java.util.List;
import java.util.Objects;

public final class StylesheetRegistry {

    private static final List<String> STYLESHEETS = List.of(
            "/css/tokens.css",
            "/css/utilities.css",
            "/css/components.css"
    );

    private StylesheetRegistry() {}

    public static List<String> all(Class<?> resourceBase) {
        return STYLESHEETS.stream()
                .map(path -> Objects.requireNonNull(
                        resourceBase.getResource(path),
                        "Stylesheet not found: " + path
                ).toExternalForm())
                .toList();
    }
}
