package ru.nuthatch.desktop.core.navigation.pipeline;

public interface NavigationGuard {

    boolean supports(Object routeKey);

    boolean canActivate(NavigationContext context);
}
