package ru.nuthatch.desktop.core.navigation.core;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.core.layout.LayoutManager;
import ru.nuthatch.desktop.core.navigation.pipeline.NavigationContext;
import ru.nuthatch.desktop.core.navigation.route.Route;
import ru.nuthatch.desktop.core.navigation.view.ViewFactory;
import ru.nuthatch.desktop.core.navigation.view.ViewInstance;
import ru.nuthatch.desktop.core.outlet.OverlayManager;
import ru.nuthatch.desktop.core.outlet.RouterOutlet;
import ru.nuthatch.desktop.core.outlet.StackOutlet;
import ru.nuthatch.desktop.core.outlet.DefaultOutlets;
import ru.nuthatch.desktop.core.ui.LifecycleAware;

import java.util.HashMap;
import java.util.Map;

@Component
public class ViewRenderer {

    private final ViewFactory viewFactory;
    private final LayoutManager layoutManager;
    private final OverlayManager overlayManager;

    private final Map<Object, ViewInstance<BaseContext>> cache = new HashMap<>();
    private final Map<String, ViewInstance<BaseContext>> rendered = new HashMap<>();

    public ViewRenderer(ViewFactory viewFactory,
                        LayoutManager layoutManager,
                        OverlayManager overlayManager) {
        this.viewFactory = viewFactory;
        this.layoutManager = layoutManager;
        this.overlayManager = overlayManager;
    }

    public void render(Object key,
                       Route route,
                       NavigationContext navCtx) {

        BaseContext context = navCtx.getRequest().contextOverride();

        ViewInstance<BaseContext> view = loadOrGet(key, route, context);

        String outletKey = route.getOutlet().value();

        if (DefaultOutlets.OVERLAY.equals(outletKey)) {
            renderOverlay(view);
        } else {
            renderStandard(outletKey, view);
        }
    }

    private void renderStandard(String outletName,
                                ViewInstance<BaseContext> view) {

        RouterOutlet outlet = layoutManager.getOutlet(outletName);

        ViewInstance<BaseContext> old = rendered.get(outletName);

        if (old != null) {
            destroyIfNeeded(old);
        }

        outlet.render(view);

        rendered.put(outletName, view);
    }

    private void renderOverlay(ViewInstance<BaseContext> view) {

        StackOutlet outlet = (StackOutlet) layoutManager.getOutlet(DefaultOutlets.OVERLAY);

        overlayManager.show();

        outlet.push(view);
    }

    private ViewInstance<BaseContext> loadOrGet(Object key,
                                                Route route,
                                                BaseContext context) {

        if (route.isCacheable()
                && context == null
                && cache.containsKey(key)) {
            return cache.get(key);
        }

        ViewInstance<BaseContext> view =
                viewFactory.load(route, context);

        if (route.isCacheable() && context == null) {
            cache.put(key, view);
        }

        return view;
    }

    private void destroyIfNeeded(ViewInstance<BaseContext> view) {

        if (view.controller() instanceof LifecycleAware lc) {
            lc.onDestroy();
        }
    }
}