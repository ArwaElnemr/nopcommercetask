
package Util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties props;

    public ConfigReader() {
    }

    public static void loadConfig() throws IOException {
        if (props == null) {
            FileInputStream fis = new FileInputStream("src/main/resources/Config.properities");
            props = new Properties();
            props.load(fis);
        }

    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}
