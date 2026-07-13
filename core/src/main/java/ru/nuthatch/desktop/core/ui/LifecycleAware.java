package ru.nuthatch.desktop.core.ui;

import ru.nuthatch.desktop.core.event.Event;
import ru.nuthatch.desktop.core.event.EventBus;
import ru.nuthatch.desktop.core.event.EventListener;

import java.util.List;

public interface LifecycleAware {

    List<Subscription<?>> getSubscriptions();

    default void onInit() {
    }

    default void onShow() {
    }

    default void onHide() {
    }

    default void onDestroy() {
        getSubscriptions().forEach(Subscription::unsubscribe);
        getSubscriptions().clear();
    }

    default <E extends Event> void subscribe(EventBus bus,
                                             Class<E> eventClass,
                                             EventListener<E> listener) {
        bus.subscribe(eventClass, listener);
        getSubscriptions().add(new Subscription<>(bus, eventClass, listener));
    }

    class Subscription<E extends Event> {
        private final EventBus bus;
        private final Class<E> clazz;
        private final EventListener<E> listener;

        Subscription(EventBus bus, Class<E> clazz, EventListener<E> listener) {
            this.bus = bus;
            this.clazz = clazz;
            this.listener = listener;
        }

        void unsubscribe() {
            bus.unsubscribe(clazz, listener);
        }
    }
}