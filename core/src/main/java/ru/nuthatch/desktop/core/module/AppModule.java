package ru.nuthatch.desktop.core.module;

/*
 TODO: Подумать об удалении. Актуально только если модули должны делать какой-то init
 Регистрация Route модулей перенесена см. RouteScanner
 */

public interface AppModule {
    default void init() {}
    default int order() { return 0; }
}
