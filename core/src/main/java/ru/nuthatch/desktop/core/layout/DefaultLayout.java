package ru.nuthatch.desktop.core.layout;

import ru.nuthatch.desktop.core.outlet.RouterOutlet;

import java.util.HashMap;
import java.util.Map;

public class DefaultLayout implements ScreenLayout {

    private final Map<String, RouterOutlet> outlets = new HashMap<>();

    @Override
    public RouterOutlet getOutlet(String name) {
        RouterOutlet outlet = outlets.get(name);

        if (outlet == null) {
            throw new IllegalStateException(
                    "Outlet not registered: " + name +
                            ". Available: " + outlets.keySet()
            );
        }

        return outlet;
    }

    @Override
    public void register(String name, RouterOutlet outlet) {
        outlets.put(name, outlet);
    }

    @Override
    public void unregister(String name) {
        outlets.remove(name);
    }
}