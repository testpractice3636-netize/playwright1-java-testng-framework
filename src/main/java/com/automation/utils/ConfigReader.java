package com.automation.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found in src/test/resources!");
            }
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String get(String key) {
       
    	String cliVal = System.getProperty(key);
        if (cliVal != null && !cliVal.isBlank()) {
            return cliVal.trim();
        }
        return properties.getProperty(key);
    	//use this below sentence alone and check once
    	// return System.getProperty(key, properties.getProperty(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }
    
    public static String getUrl() {
        String env = get("env"); // qa or staging
        return get(env + ".url");
    }
}
