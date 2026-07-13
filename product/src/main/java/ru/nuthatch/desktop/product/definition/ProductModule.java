package ru.nuthatch.desktop.product.definition;

import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.module.AppModule;

/*
 TODO: Подумать об удалении. Актуально только если модули должны делать какой-то init
 Регистрация Route модулей перенесена см. RouteScanner
 */

@Component
public class ProductModule implements AppModule {

    @Override
    public int order() {
        // Возвращаем "0" - основной модуль первый в списке
        return AppModule.super.order();
    }
}
