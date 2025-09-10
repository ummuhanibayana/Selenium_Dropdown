package com.myproject.tests.testng;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
@Test
public class T_9_ReadingProperties {
    public void reading_from_properties_test() throws IOException {

        Properties properties = new Properties();

        FileInputStream file = new FileInputStream("configuration.properties");

        properties.load(file);
        System.out.println("properties.getProperty(\"browser\") = " + properties.getProperty("browser"));
    }
}
