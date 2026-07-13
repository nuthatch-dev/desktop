package ru.nuthatch.desktop.core.event;

import javafx.application.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
public class EventBus {

    private static final Logger log = LoggerFactory.getLogger(EventBus.class);

    private final Map<Class<? extends Event>,
            List<EventListener<? extends Event>>> listeners = new ConcurrentHashMap<>();

    public <E extends Event> void subscribe(Class<E> eventClass, EventListener<E> listener) {
        listeners
                .computeIfAbsent(eventClass, k -> new CopyOnWriteArrayList<>())
                .add(listener);
    }

    public <E extends Event> void unsubscribe(Class<E> eventClass, EventListener<E> listener) {
        List<EventListener<? extends Event>> list = listeners.get(eventClass);
        if (list != null) {
            list.remove(listener);
        }
    }

    public <E extends Event> void publish(E event) {
        // Публикация всегда в FX Thread — для UI-событий:
        if (Platform.isFxApplicationThread()) {
            dispatch(event);
        } else {
            Platform.runLater(() -> dispatch(event));
        }
    }

    @SuppressWarnings("unchecked")
    private <E extends Event> void dispatch(E event) {
        List<EventListener<? extends Event>> list = listeners.get(event.getClass());
        if (list != null) {
            for (EventListener<? extends Event> listener : new ArrayList<>(list)) {
                try {
                    ((EventListener<E>) listener).onEvent(event);
                } catch (Exception e) {
                    log.error("EventListener failed for event {}", event.getClass().getSimpleName(), e);
                }
            }
        }
    }

}
