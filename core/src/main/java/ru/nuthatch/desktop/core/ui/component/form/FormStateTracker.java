package ru.nuthatch.desktop.core.ui.component.form;

import javafx.beans.property.Property;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.nuthatch.desktop.core.ui.component.field.FieldDefinition;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
@Scope("prototype")
public class FormStateTracker {

    private Map<Property<?>, Object> snapshot;

    public void takeSnapshot(List<FieldDefinition<?>> fields) {
        snapshot = new HashMap<>();

        fields.forEach(f ->
                snapshot.put(f.property(), f.property().getValue())
        );
    }

    public boolean isDirty(List<FieldDefinition<?>> fields) {
        if (snapshot == null) return false;

        return fields.stream()
                .anyMatch(f ->
                        !Objects.equals(snapshot.get(f.property()), f.property().getValue())
                );
    }

    @SuppressWarnings("unchecked")
    public void reset(List<FieldDefinition<?>> fields) {
        if (snapshot == null) return;

        fields.forEach(f -> restore((FieldDefinition<Object>) f));
    }

    public void clear() {
        snapshot = null;
    }

    @SuppressWarnings("unchecked")
    private <T> void restore(FieldDefinition<T> f) {
        Property<T> property = f.property();
        property.setValue((T) snapshot.get(property));
    }
}
