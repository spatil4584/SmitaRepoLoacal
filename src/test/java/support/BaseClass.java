//package support;
//
//import java.util.Properties;
//
//import org.openqa.selenium.WebDriver;
//
//public class BaseClass {
//public static WebDriver driver;
//public Properties config;
//
//}

package support;

import org.openqa.selenium.WebDriver;

public class BaseClass {
    public static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("Driver has not been initialized. Hooks.setup() must run first.");
        }
        return driver;
    }
}