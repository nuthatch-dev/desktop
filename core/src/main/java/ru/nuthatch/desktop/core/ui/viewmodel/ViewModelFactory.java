package ru.nuthatch.desktop.core.ui.viewmodel;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class ViewModelFactory {

    private final ApplicationContext context;

    public ViewModelFactory(ApplicationContext context) {
        this.context = context;
    }

    public <VM extends ViewModel> VM create(Class<VM> type) {
        return context.getBean(type);
    }
}
