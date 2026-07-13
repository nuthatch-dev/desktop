package ru.nuthatch.desktop.product;

import javafx.application.Application;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import ru.nuthatch.desktop.core.FxApplication;

@SpringBootApplication(scanBasePackages = "ru.nuthatch.desktop")
public class ProductApplication extends FxApplication {

    public static void main(String[] args) {
        Application.launch(ProductApplication.class, args);
    }

    @Override
    protected ConfigurableApplicationContext initSpring() {
        return SpringApplication.run(ProductApplication.class);
    }
}
