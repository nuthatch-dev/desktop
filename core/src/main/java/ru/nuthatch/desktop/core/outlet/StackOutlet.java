package ru.nuthatch.desktop.core.outlet;

import javafx.scene.layout.StackPane;
import ru.nuthatch.desktop.core.navigation.view.ViewInstance;
import ru.nuthatch.desktop.core.ui.LifecycleAware;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackOutlet implements RouterOutlet {

    public enum Mode {
        SINGLE,
        STACK
    }

    private final StackPane root;
    private final Mode mode;

    private ViewInstance<?> current;
    private final Deque<ViewInstance<?>> stack = new ArrayDeque<>();

    public StackOutlet(StackPane root, Mode mode) {
        this.root = root;
        this.mode = mode;
    }

    @Override
    public void render(ViewInstance<?> view) {
        if (mode == Mode.SINGLE) {
            replace(view);
        } else {
            push(view);
        }
    }

    private void replace(ViewInstance<?> view) {
        if (current != null) {
            destroy(current);
        }

        root.getChildren().setAll(view.root());
        current = view;

        show(view);
    }

    public void push(ViewInstance<?> view) {
        stack.push(view);
        root.getChildren().add(view.root());
        show(view);
    }

    public void pop() {
        if (stack.isEmpty()) return;

        ViewInstance<?> view = stack.pop();
        destroy(view);
        root.getChildren().remove(view.root());
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }

    private void show(ViewInstance<?> view) {
        if (view.controller() instanceof LifecycleAware lc) {
            lc.onShow();
        }
    }

    private void destroy(ViewInstance<?> view) {
        if (view.controller() instanceof LifecycleAware lc) {
            lc.onHide();
            lc.onDestroy();
        }
    }
}
