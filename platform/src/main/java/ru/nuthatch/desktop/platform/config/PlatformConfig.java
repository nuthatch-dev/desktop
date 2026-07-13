package ru.nuthatch.desktop.platform.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

@Configuration
public class PlatformConfig {

    @Bean(destroyMethod = "shutdown")
    public ScheduledExecutorService tokenScheduler() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
