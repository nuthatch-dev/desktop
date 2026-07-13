package ru.nuthatch.desktop.core.module;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.navigation.route.RouteRegistry;

import java.util.Comparator;
import java.util.List;

/*
 TODO: Подумать об удалении. Актуально только если модули должны делать какой-то init
 Регистрация Route модулей перенесена см. RouteScanner
 */

@Component
public class ModuleManager {

    private final List<AppModule> modules;

    public ModuleManager(List<AppModule> modules) {
        this.modules = modules;
    }

    @PostConstruct
    public void init() {
        modules.stream()
                .sorted(Comparator.comparingInt(AppModule::order))
                .forEach(AppModule::init);
    }
}
