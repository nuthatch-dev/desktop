package ru.nuthatch.desktop.core.navigation.core;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.context.BaseContext;

import java.util.ArrayDeque;
import java.util.Deque;

@Component
public class NavigationService {

    private final NavigationExecutor executor;

    private final Deque<String> backStack = new ArrayDeque<>();
    private String currentRoute;

    public NavigationService(NavigationExecutor executor) {
        this.executor = executor;
    }

    public void navigate(String key, BaseContext context) {

        if (key == null) {
            throw new IllegalArgumentException("Navigation key is null");
        }

        if (currentRoute != null) {
            backStack.push(currentRoute);
        }

        currentRoute = key;

        executor.executeNavigate(key, context);
    }

    public void back() {
        if (backStack.isEmpty()) return;

        String prev = backStack.pop();
        currentRoute = prev;

        executor.executeNavigate(prev, null);
    }

    public boolean canGoBack() {
        return !backStack.isEmpty();
    }
}