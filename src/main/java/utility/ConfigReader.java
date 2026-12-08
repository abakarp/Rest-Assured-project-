package utility;

import java.util.*;
import java.io.*;

public class ConfigReader {

	public static void main(String[] args) {
		System.out.println(ConfigReader.get("base.url"));
		
	}
	private static Properties prop;

    static {
        try {
      		 String path=System.getProperty("user.dir")+"\\src\\main\\java\\data.properties";
            FileInputStream fis = new FileInputStream
            (path);
            prop = new Properties();
            prop.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Config not loaded");
        }
    }

    public static String get(String key) {
        return prop.getProperty(key);
    }

}
