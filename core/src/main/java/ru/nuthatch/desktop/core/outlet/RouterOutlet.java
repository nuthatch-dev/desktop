package ru.nuthatch.desktop.core.outlet;

import ru.nuthatch.desktop.core.navigation.view.ViewInstance;

public interface RouterOutlet {

    void render(ViewInstance<?> view);

}
