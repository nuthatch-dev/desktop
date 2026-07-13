package ru.nuthatch.desktop.core.ui;

import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.layout.DefaultLayout;
import ru.nuthatch.desktop.core.layout.LayoutManager;
import ru.nuthatch.desktop.core.outlet.DefaultOutlets;
import ru.nuthatch.desktop.core.outlet.OverlayManager;
import ru.nuthatch.desktop.core.outlet.StackOutlet;

@Component
public class UiBootstrap {

    private final LayoutManager layoutManager;
    private final OverlayManager overlayManager;

    public UiBootstrap(LayoutManager layoutManager,
                       OverlayManager overlayManager) {
        this.layoutManager = layoutManager;
        this.overlayManager = overlayManager;
    }

    public Parent createRoot() {

        BorderPane root = new BorderPane();

        StackPane contentLayer = new StackPane();
        StackPane overlayLayer = new StackPane();

        overlayLayer.setVisible(false);
        overlayLayer.setManaged(false);

        // content — в центр
        root.setCenter(contentLayer);

        // overlay — поверх (через StackPane-обёртку)
        StackPane wrapper = new StackPane(contentLayer, overlayLayer);
        root.setCenter(wrapper);

        // init
        overlayManager.init(overlayLayer);

        DefaultLayout defaultLayout = new DefaultLayout();

        defaultLayout.register(DefaultOutlets.ROOT,
                new StackOutlet(contentLayer, StackOutlet.Mode.SINGLE));

        defaultLayout.register(DefaultOutlets.OVERLAY,
                new StackOutlet(overlayLayer, StackOutlet.Mode.STACK));

        layoutManager.setLayout(defaultLayout);

        return root;
    }
}
