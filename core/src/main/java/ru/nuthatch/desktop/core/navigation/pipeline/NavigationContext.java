package ru.nuthatch.desktop.core.navigation.pipeline;

import lombok.Getter;
import lombok.Setter;
import ru.nuthatch.desktop.core.context.BaseContext;
import ru.nuthatch.desktop.core.navigation.route.Route;

@Getter
public class NavigationContext {

    private final NavigationRequest request;
    private final Route route;

    @Setter
    private BaseContext context;
    private boolean cancelled;

    public NavigationContext(NavigationRequest request,
                             Route route) {
        this.request = request;
        this.route = route;
    }

    public void cancel() {
        this.cancelled = true;
    }
}
