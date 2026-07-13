package ru.nuthatch.desktop.core.navigation.route;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class RouteRegistry {

    private final Map<String, Route> routes = new HashMap<>();

    public RouteRegistry(RouteScanner scanner) {
        for (Route route : scanner.scan()) {
            register(route);
        }
    }

    private void register(Route route) {
        routes.put(route.getPath(), route);
    }

    public Route get(String path) {
        return routes.get(path);
    }
}
