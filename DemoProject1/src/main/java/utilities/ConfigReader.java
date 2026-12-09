package utilities;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    public static Properties getProperties() {

        Properties prop = new Properties();

        try {
            FileInputStream fis =
                    new FileInputStream("src/main/resources/config.properties");

            prop.load(fis);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return prop;
    }
}
