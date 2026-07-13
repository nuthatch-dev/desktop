package ru.nuthatch.desktop.core.ui.component.form;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import ru.nuthatch.desktop.core.ui.component.field.FieldDefinition;
import ru.nuthatch.desktop.core.ui.viewmodel.FormViewModel;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseFormViewModel implements FormViewModel {

    private final FormStateTracker tracker;

    private final BooleanProperty editMode = new SimpleBooleanProperty(false);
    private final BooleanProperty dirty = new SimpleBooleanProperty(false);

    private FormGroup form;
    private List<FieldDefinition<?>> fields;

    protected BaseFormViewModel(FormStateTracker tracker) {
        this.tracker = tracker;
    }

    /**
     * Наследники описывают поля здесь (один раз)
     */
    protected abstract List<FieldDefinition<?>> buildFields();

    /**
     * Вызывается ПОСЛЕ создания объекта (в конструкторе наследника)
     */
    protected void initForm() {
        // ✅ фиксируем fields один раз
        this.fields = List.copyOf(buildFields());

        // ✅ безопасно преобразуем в FormField (без capture-of-?)
        List<FormField<?>> formFields = toFormFields(this.fields);

        this.form = new FormGroup(formFields);

        initEditModeHandling();
        initDirtyTracking();
    }

    /**
     * 🔥 Ключевой метод — убирает проблему capture of ?
     */
    private List<FormField<?>> toFormFields(List<FieldDefinition<?>> defs) {
        List<FormField<?>> result = new ArrayList<>(defs.size());

        for (FieldDefinition<?> def : defs) {
            result.add(new FormField<>(def));
        }

        return result;
    }

    private void initEditModeHandling() {
        editMode.addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                tracker.takeSnapshot(fields);
                dirty.set(false);
            } else {
                tracker.clear();
                dirty.set(false);
            }
        });
    }

    private void initDirtyTracking() {
        fields.forEach(f ->
                f.property().addListener((obs, o, n) ->
                        dirty.set(tracker.isDirty(fields))
                )
        );
    }

    @Override
    public List<FieldDefinition<?>> getFields() {
        return fields;
    }

    @Override
    public BooleanProperty editModeProperty() {
        return editMode;
    }

    @Override
    public BooleanProperty dirtyProperty() {
        return dirty;
    }

    @Override
    public void reset() {
        tracker.reset(fields);
        dirty.set(false);
    }

    @Override
    public FormGroup getForm() {
        return form;
    }
}