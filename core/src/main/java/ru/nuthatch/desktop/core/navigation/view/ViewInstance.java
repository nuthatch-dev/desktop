package ru.nuthatch.desktop.core.navigation.view;

import javafx.scene.Parent;
import ru.nuthatch.desktop.core.context.BaseContext;

public record ViewInstance<C extends BaseContext>(
        Parent root,
        Object controller,
        C context) {
}
