package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public static String getProperty(String key) {
        if (prop == null) {
            prop = new Properties();
            try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
                prop.load(is);
            } catch (Exception e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
        return prop.getProperty(key);
    }
}