package ru.nuthatch.desktop.core.outlet;

import javafx.scene.layout.StackPane;
import org.springframework.stereotype.Component;

@Component
public class OverlayManager {

    private StackPane backdrop;

    public void init(StackPane backdrop) {
        this.backdrop = backdrop;
    }

    public void show() {
        backdrop.setManaged(true);
        backdrop.setVisible(true);
        backdrop.toFront();
    }

    public void hide() {
        backdrop.setVisible(false);
        backdrop.setManaged(false);
    }
}