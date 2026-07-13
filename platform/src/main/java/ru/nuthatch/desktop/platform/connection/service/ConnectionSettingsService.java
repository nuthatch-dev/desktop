package ru.nuthatch.desktop.platform.connection.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import jakarta.annotation.PostConstruct;
import lombok.Getter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.nuthatch.desktop.platform.config.ConnectionProperties;
import ru.nuthatch.desktop.platform.connection.model.ConnectionProfile;
import ru.nuthatch.desktop.platform.connection.model.ConnectionSettingsDto;
import ru.nuthatch.desktop.platform.connection.model.SettingsUtils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Service
public class ConnectionSettingsService {

    private static final Logger log = LoggerFactory.getLogger(ConnectionSettingsService.class);

    private static final String FILE_PREFIX = "connection";
    private static final String TEMPORARY_FILE_SUFFIX = ".tmp";
    private static final Path CONFIG_PATH = Path.of(
            System.getProperty("user.home"),
            ".nuthatch",
            "connection.json");

    private final ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);

    @Getter
    private final ConnectionProfile profile;
    private final ConnectionProperties connectionProperties;

    public ConnectionSettingsService(ConnectionProperties connectionProperties) {
        this.connectionProperties = connectionProperties;
        this.profile = new ConnectionProfile();
    }

    @PostConstruct
    public void init() {
        load();
    }

    public void update(ConnectionProfile newProfile) {
        profile.applyFrom(newProfile);
        saveSafe();
    }

    private void load() {
        try {
            ConnectionSettingsDto dto;

            if (Files.exists(CONFIG_PATH)) {
                dto = mapper.readValue(CONFIG_PATH.toFile(), ConnectionSettingsDto.class);
            } else {
                log.info("Config file not found, creating default config");
                dto = SettingsUtils.getDefaultSettings(connectionProperties);
                save(dto);
            }

            SettingsUtils.apply(profile, dto);
        } catch (Exception e) {
            log.warn("Failed to load config, fallback to defaults", e);

            ConnectionSettingsDto fallback = SettingsUtils.getDefaultSettings(connectionProperties);
            SettingsUtils.apply(profile, fallback);

            // пробуем перезаписать файл нормальными значениями
            try {
                save(fallback);
            } catch (Exception ex) {
                log.error("Failed to write fallback config", ex);
            }
        }
    }

    // Save

    private void saveSafe() {
        try {
            save(SettingsUtils.toDto(profile));
        } catch (Exception e) {
            log.error("Failed to save config", e);
        }
    }

    private void save(ConnectionSettingsDto dto) throws IOException {

        Files.createDirectories(CONFIG_PATH.getParent());

        Path tempFile = Files.createTempFile(CONFIG_PATH.getParent(), FILE_PREFIX, TEMPORARY_FILE_SUFFIX);

        mapper.writeValue(tempFile.toFile(), dto);

        Files.move(
                tempFile,
                CONFIG_PATH,
                StandardCopyOption.REPLACE_EXISTING,
                StandardCopyOption.ATOMIC_MOVE
        );
    }
}
