package utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static Properties initProperties() {
        try {
            InputStream is = ConfigReader.class.getClassLoader()
                    .getResourceAsStream("config.properties");

            Properties prop = new Properties();
            prop.load(is);
            return prop;
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getProperty(String key) {
        return prop.getProperty(key);
    }
}
