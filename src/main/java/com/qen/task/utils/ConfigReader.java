package com.qen.task.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    public static void loadConfig() {

        properties = new Properties();

        try {

            InputStream inputStream =
            ConfigReader.class
            .getClassLoader()
            .getResourceAsStream(
            "config.properties");

            properties.load(inputStream);
        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }

    public static String getProperty(
            String key) {

        return properties.getProperty(key);
    }
}