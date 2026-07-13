package ru.nuthatch.desktop.core.ui.component.tab;

import javafx.scene.control.ToggleButton;

public record TabDefinition(
        String route,
        ToggleButton button
) {
}
