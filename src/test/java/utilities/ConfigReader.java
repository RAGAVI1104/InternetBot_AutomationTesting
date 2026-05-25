package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    static {
        try {
            prop = new Properties();
            FileInputStream file = new FileInputStream("src/test/resources/config.properties");
            prop.load(file);
        } catch (Exception e) {
            System.out.println("Error loading config.properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        try {
            return prop.getProperty(key);
        } catch (Exception e) {
            System.out.println("Error reading property: " + key);
            return null;
        }
    }

    public static int getTimeout() {
        try {
            return Integer.parseInt(prop.getProperty("timeout"));
        } catch (Exception e) {
            System.out.println("Invalid timeout value. Default timeout 10 used.");
            return 10;
        }
    }
}