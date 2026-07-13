package ru.nuthatch.desktop.core.event;

@FunctionalInterface
public interface EventListener<E extends Event> {

    void onEvent(E event);
}
