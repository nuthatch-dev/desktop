package ru.nuthatch.desktop.core.navigation.pipeline;

public interface NavigationInterceptor {

    default boolean supports(Object routeKey) {
        return true;
    }

    default void before(NavigationContext context) {}

    default void after(NavigationContext context) {}
}