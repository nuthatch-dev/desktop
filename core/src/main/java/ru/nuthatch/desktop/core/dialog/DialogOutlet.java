package ru.nuthatch.desktop.core.dialog;

import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import ru.nuthatch.desktop.core.navigation.view.ViewInstance;
import ru.nuthatch.desktop.core.outlet.RouterOutlet;
import ru.nuthatch.desktop.core.ui.LifecycleAware;

import java.util.ArrayDeque;
import java.util.Deque;

public class DialogOutlet {

    private final StackPane root;

    private final StackPane overlay = new StackPane();
    private final StackPane container = new StackPane();

    private final Deque<ViewInstance<?>> stack = new ArrayDeque<>();

    public DialogOutlet(StackPane root) {
        this.root = root;

        overlay.getStyleClass().add("dialog-overlay");

        overlay.setVisible(false);
        overlay.setManaged(false); // 👈 КЛЮЧ
        overlay.setPickOnBounds(true);

        root.getChildren().addAll(overlay, container);
    }

    public void push(ViewInstance<?> view) {

        if (stack.isEmpty()) {
            showOverlay();
        }

        stack.push(view);

        StackPane wrapper = new StackPane(view.root());
        StackPane.setAlignment(wrapper, Pos.CENTER);

        container.getChildren().add(wrapper);

        if (view.controller() instanceof LifecycleAware lc) {
            lc.onShow();
        }
    }

    public void pop() {

        if (stack.isEmpty()) return;

        ViewInstance<?> view = stack.pop();

        if (view.controller() instanceof LifecycleAware lc) {
            lc.onHide();
            lc.onDestroy();
        }

        container.getChildren().removeLast();

        if (stack.isEmpty()) {
            hideOverlay();
        }
    }

    private void showOverlay() {
        overlay.setManaged(true);
        overlay.setVisible(true);

        overlay.toFront();
        container.toFront();
    }

    private void hideOverlay() {
        overlay.setVisible(false);
        overlay.setManaged(false);
    }
}