package ru.nuthatch.desktop.core.ui.component.form;

import javafx.scene.Node;
import ru.nuthatch.desktop.core.ui.viewmodel.FormViewModel;

public interface FormContainer {

    Node build(FormViewModel viewModel);
}
