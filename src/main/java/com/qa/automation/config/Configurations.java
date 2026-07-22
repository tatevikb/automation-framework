package com.qa.automation.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Configurations {
    private static final String CONFIG_FILE = "application.properties";
    private static final Properties PROPERTIES = loadProperties();

    private Configurations() {
    }

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }
        return PROPERTIES.getProperty(key);
    }

    public static String getOrDefault(String key, String defaultValue) {
        String value = get(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String value = get(key);
        return value == null || value.isBlank() ? defaultValue : Boolean.parseBoolean(value);
    }

    public static String uiBaseUrl() {
        return getOrDefault("ui.base.url", "http://127.0.0.1:4173");
    }

    public static String apiBaseUrl() {
        return getOrDefault("api.base.url", "http://127.0.0.1:4173");
    }

    public static String username() {
        return getOrDefault("app.username", "standard_user");
    }

    public static String password() {
        return getOrDefault("app.password", "password123");
    }

    private static Properties loadProperties() {
        Properties properties = new Properties();
        try (InputStream stream = Configurations.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (stream == null) {
                throw new IllegalStateException(CONFIG_FILE + " was not found in classpath resources.");
            }
            properties.load(stream);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load " + CONFIG_FILE + ".", exception);
        }
    }

    public static String browser() {
        return getOrDefault("browser", "chrome");
    }

    public static boolean headless() {
        return getBoolean("headless", true);
    }
}
