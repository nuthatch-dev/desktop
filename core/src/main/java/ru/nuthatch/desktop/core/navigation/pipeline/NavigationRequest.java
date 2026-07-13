package ru.nuthatch.desktop.core.navigation.pipeline;

import ru.nuthatch.desktop.core.context.BaseContext;

public record NavigationRequest(
        Object key,
        BaseContext contextOverride) {
}
