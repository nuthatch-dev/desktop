package ru.nuthatch.desktop.core.layout;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.outlet.RouterOutlet;

@Component
public class LayoutManager {

    private ScreenLayout currentLayout;

    public void setLayout(ScreenLayout layout) {
        this.currentLayout = layout;
    }

    public RouterOutlet getOutlet(String name) {
        ensureLayout();
        return currentLayout.getOutlet(name);
    }

    public void register(String name, RouterOutlet outlet) {
        ensureLayout();
        currentLayout.register(name, outlet);
    }

    public void unregister(String name) {
        ensureLayout();
        currentLayout.unregister(name);
    }

    private void ensureLayout() {
        if (currentLayout == null) {
            throw new IllegalStateException("No layout set");
        }
    }
}