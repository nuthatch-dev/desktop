package ru.nuthatch.desktop.core.layout;

import ru.nuthatch.desktop.core.outlet.RouterOutlet;

public interface ScreenLayout {

    RouterOutlet getOutlet(String name);

    void register(String name, RouterOutlet outlet);

    void unregister(String name);
}