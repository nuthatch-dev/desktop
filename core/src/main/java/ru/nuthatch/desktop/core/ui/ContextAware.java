package ru.nuthatch.desktop.core.ui;

import ru.nuthatch.desktop.core.context.BaseContext;

public interface ContextAware<C extends BaseContext> {

    void setContext(C context);
}
