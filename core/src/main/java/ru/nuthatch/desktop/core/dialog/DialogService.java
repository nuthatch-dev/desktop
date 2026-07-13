package ru.nuthatch.desktop.core.dialog;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.core.layout.LayoutManager;
import ru.nuthatch.desktop.core.navigation.core.NavigationService;
import ru.nuthatch.desktop.core.outlet.OverlayManager;
import ru.nuthatch.desktop.core.outlet.StackOutlet;
import ru.nuthatch.desktop.core.outlet.DefaultOutlets;

@Component
public class DialogService {

    private final NavigationService navigation;
    private final LayoutManager layoutManager;
    private final OverlayManager overlayManager;

    public DialogService(NavigationService navigation,
                         LayoutManager layoutManager,
                         OverlayManager overlayManager) {
        this.navigation = navigation;
        this.layoutManager = layoutManager;
        this.overlayManager = overlayManager;
    }

    public <C extends BaseContext> void open(String route, C context) {
        navigation.navigate(route, context);
    }

    public void close() {
        StackOutlet outlet = (StackOutlet) layoutManager.getOutlet(DefaultOutlets.OVERLAY);

        outlet.pop();

        if (outlet.isEmpty()) {
            overlayManager.hide();
        }
    }
}