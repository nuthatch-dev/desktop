package ru.nuthatch.desktop.core.ui;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseController implements LifecycleAware {

    private final List<Subscription<?>> subscriptions = new ArrayList<>();

    @Override
    public List<Subscription<?>> getSubscriptions() {
        return subscriptions;
    }
}
