package ru.nuthatch.desktop.core.event;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

// Хелпер для контроллеров
@Component
@Scope("prototype")
public class EventSubscriptions implements Disposable {

    private final EventBus bus;
    private final List<Runnable> unsubscribers = new ArrayList<>();

    public EventSubscriptions(EventBus bus) {
        this.bus = bus;
    }

    public <E extends Event> void add(Class<E> type, EventListener<E> listener) {
        bus.subscribe(type, listener);
        unsubscribers.add(() -> bus.unsubscribe(type, listener));
    }

    @Override
    public void dispose() {
        unsubscribers.forEach(Runnable::run);
        unsubscribers.clear();
    }
}
