package ru.nuthatch.desktop.product.definition;

import ru.nuthatch.desktop.core.outlet.OutletKey;

public final class ProductOutlets {

    public static final OutletKey ROOT = new OutletKey("root");
    public static final OutletKey OVERLAY = new OutletKey("overlay");
    public static final OutletKey MAIN_CENTER = new OutletKey("main-center");
    public static final OutletKey MAIN_BOTTOM = new OutletKey("main-bottom");
    public static final OutletKey DASHBOARD = new OutletKey("dashboard");
    public static final OutletKey PROJECT_TITLE_TABS = new OutletKey("project-title-tabs");

    private ProductOutlets() {}
}