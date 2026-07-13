package ru.nuthatch.desktop.product.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.nuthatch.desktop.core.layout.LayoutManager;

@Configuration
public class ProductConfig {

    @Bean
    public LayoutManager layoutManager() {
        return new LayoutManager();
    }
}
