package org;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {
    private static Properties props = new Properties();

    static {
        try (InputStream input =
                     ConfigLoader.class.getClassLoader()
                             .getResourceAsStream("setup.properties")) {

            props.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Cannot load properties", e);
        }
    }

    public static String getProperty(String key) {
        return props.getProperty(key);
    }
}
