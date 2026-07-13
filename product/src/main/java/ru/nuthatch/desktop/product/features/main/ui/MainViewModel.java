package ru.nuthatch.desktop.product.features.main.ui;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.viewmodel.ViewModel;
import ru.nuthatch.desktop.product.features.main.domain.MainService;

@Component
@Scope("prototype")
public class MainViewModel implements ViewModel {

    private final MainService service;

    public MainViewModel(MainService service) {
        this.service = service;
    }

    public void onConnectionSettings() {
        service.openConnectionSettings();
    }
}
