package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	public static Properties properties = new Properties();

	public static void loadConfig() {
		properties = new Properties();

		try {
			FileInputStream fs = new FileInputStream("src/main/resources/config.properties");
			properties.load(fs);
		}catch (IOException e) {
			e.printStackTrace();
			System.out.println("Failed to load config file");
		}
	}

	public static String getProperty(String key) {
		return properties.getProperty(key);
	}
}
