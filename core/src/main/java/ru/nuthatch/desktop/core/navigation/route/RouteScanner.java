package ru.nuthatch.desktop.core.navigation.route;

import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class RouteScanner {

    private final ApplicationContext context;

    public RouteScanner(ApplicationContext context) {
        this.context = context;
    }

    public List<Route> scan() {
        List<Route> result = new ArrayList<>();

        Map<String, Object> beans = context.getBeansWithAnnotation(RouteContainer.class);

        for (Object bean : beans.values()) {

            Class<?> clazz = org.springframework.aop.support.AopUtils.getTargetClass(bean);

            for (Field field : clazz.getDeclaredFields()) {
                if (!field.isAnnotationPresent(RouteDefinition.class)) continue;

                if (!Modifier.isStatic(field.getModifiers())) continue;

                field.setAccessible(true);

                try {
                    Route route = (Route) field.get(null);
                    result.add(route);
                } catch (Exception e) {
                    throw new RuntimeException("Failed to load route: " + field, e);
                }
            }
        }

        return result;
    }
}