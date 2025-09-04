package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    public static void loadConfig() {
        // Ambil nilai env dari gradle (default = staging)
        String env = System.getProperty("env", "staging");
        String fileName = env + ".properties";

        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            if (input == null) {
                throw new RuntimeException("Properties file not found: " + fileName);
            }
            properties.load(input);
            System.out.println(">>> Loaded config: " + fileName);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load properties file for env: " + env, e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}
