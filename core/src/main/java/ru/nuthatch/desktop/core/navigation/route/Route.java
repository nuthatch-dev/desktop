package ru.nuthatch.desktop.core.navigation.route;

import lombok.Getter;
import ru.nuthatch.desktop.core.outlet.OutletKey;
import ru.nuthatch.desktop.core.ui.viewmodel.ViewModel;

// TODO: Возможно подумать о типизации
@Getter
public final class Route {

    private final String path;
    private final Class<?> controller;
    private final Class<? extends ViewModel> viewModel;
    private final boolean cacheable;
    private final OutletKey outlet;

    private Route(Builder builder) {
        this.path = builder.path;
        this.controller = builder.controller;
        this.viewModel = builder.viewModel;
        this.cacheable = builder.cacheable;
        this.outlet = builder.outlet;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String path;
        private Class<?> controller;
        private Class<? extends ViewModel> viewModel;
        private boolean cacheable;
        private OutletKey outlet;

        public Builder path(String path) {
            this.path = path;
            return this;
        }

        public Builder controller(Class<?> controller) {
            this.controller = controller;
            return this;
        }

        public Builder viewModel(Class<? extends ViewModel> viewModel) {
            this.viewModel = viewModel;
            return this;
        }

        public Builder cacheable(boolean cacheable) {
            this.cacheable = cacheable;
            return this;
        }

        public Builder outlet(OutletKey outlet) {
            this.outlet = outlet;
            return this;
        }

        public Route build() {
            // минимальная валидация
            if (path == null || controller == null || outlet == null) {
                throw new IllegalStateException("Route is not fully defined");
            }
            return new Route(this);
        }
    }
}
