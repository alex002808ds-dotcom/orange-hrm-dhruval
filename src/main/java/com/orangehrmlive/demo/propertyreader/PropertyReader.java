package com.orangehrmlive.demo.propertyreader;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {


    private static Properties properties = new Properties();

    //Load file one time
    static {
        try {
            FileInputStream file = new FileInputStream("src/test/resources/config.properties");
            properties= new Properties();
            properties.load(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Method to get values
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}
