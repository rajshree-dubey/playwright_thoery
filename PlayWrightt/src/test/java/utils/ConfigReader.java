package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();
    static {
        String env = System.getProperty("env");
        if (env == null) {
            env = "qa"; // default
        }
        try {
            FileInputStream fis = new FileInputStream(
                    "src/test/resources/config-" + env + ".properties"
            );
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config file for env: " + env);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
