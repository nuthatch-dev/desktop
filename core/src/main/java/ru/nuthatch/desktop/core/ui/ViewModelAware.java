package ru.nuthatch.desktop.core.ui;

import ru.nuthatch.desktop.core.ui.viewmodel.ViewModel;

public interface ViewModelAware<VM extends ViewModel> {

    void setViewModel(VM viewModel);
}
