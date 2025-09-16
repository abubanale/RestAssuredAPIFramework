package com.qa.api.manager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    //Properties class is used to read the properties

    static Properties properties = new Properties();

    // why static block - the moment ConfigManager class is executed,
    //- static block will be loaded first

    static {
        InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config/config.properties");

        if (input != null) {

            try {
                properties.load(input);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    //to get the properties
    public static String get(String key) {
        return properties.getProperty(key);

    }

    //to set the properties
    public static void set(String key, String value) {
        properties.setProperty(key, value);
    }

}
