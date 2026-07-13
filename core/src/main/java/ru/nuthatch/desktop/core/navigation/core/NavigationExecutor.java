package ru.nuthatch.desktop.core.navigation.core;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.core.navigation.pipeline.NavigationContext;
import ru.nuthatch.desktop.core.navigation.pipeline.NavigationPipeline;
import ru.nuthatch.desktop.core.navigation.pipeline.NavigationRequest;
import ru.nuthatch.desktop.core.navigation.route.Route;
import ru.nuthatch.desktop.core.navigation.route.RouteRegistry;

@Component
public class NavigationExecutor {

    private final RouteRegistry registry;
    private final NavigationPipeline pipeline;
    private final ViewRenderer renderer;

    public NavigationExecutor(RouteRegistry registry,
                              NavigationPipeline pipeline,
                              ViewRenderer renderer) {
        this.registry = registry;
        this.pipeline = pipeline;
        this.renderer = renderer;
    }

    public void executeNavigate(String key, BaseContext context) {

        Route route = registry.get(key);
        if (route == null) {
            throw new IllegalArgumentException("Route not found: " + key);
        }

        NavigationRequest request = new NavigationRequest(key, context);

        NavigationContext navCtx = new NavigationContext(request, route);

        if (!pipeline.executeBefore(navCtx)) return;

        renderer.render(key, route, navCtx);

        pipeline.executeAfter(navCtx);
    }
}