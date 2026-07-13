package ru.nuthatch.desktop.product.features.title.ui;

import javafx.beans.property.*;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.field.*;
import ru.nuthatch.desktop.core.ui.component.field.renderer.DateFieldRenderer;
import ru.nuthatch.desktop.core.ui.component.field.renderer.IntegerFieldRenderer;
import ru.nuthatch.desktop.core.ui.component.field.renderer.TextFieldRenderer;
import ru.nuthatch.desktop.core.ui.component.form.BaseFormViewModel;
import ru.nuthatch.desktop.core.ui.component.form.FormStateTracker;

import java.time.LocalDate;
import java.util.List;

@Component
@Scope("prototype")
public class PermanentObjectInfoViewModel extends BaseFormViewModel {

    private final StringProperty name = new SimpleStringProperty();
    private final ObjectProperty<LocalDate> startDate = new SimpleObjectProperty<>();
    private final IntegerProperty floors = new SimpleIntegerProperty();
    private final ObjectProperty<Integer> floorsObject = floors.asObject();

    public PermanentObjectInfoViewModel(FormStateTracker tracker) {
        super(tracker);

        // после инициализации полей
        initForm();
    }

    @Override
    protected List<FieldDefinition<?>> buildFields() {
        return List.of(
                new FieldDefinition<>(
                        "Название",
                        new TextFieldRenderer(),
                        name,
                        true,
                        null,
                        null,
                        "Введите название"
                ),
                new FieldDefinition<>(
                        "Дата начала",
                        new DateFieldRenderer(),
                        startDate,
                        true,
                        null,
                        null,
                        null
                ),
                new FieldDefinition<>(
                        "Этажность",
                        new IntegerFieldRenderer(),
                        floorsObject,
                        true,
                        null,
                        null,
                        null
                )
        );
    }

    @Override
    public void save() {
        // только бизнес-логика
    }
}