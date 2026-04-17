package factory;

import org.openqa.selenium.WebDriver;

public class DriverFactory {
    // A single, globally shared driver instance
    private static WebDriver driver;

    public static void setDriver(WebDriver driverInstance) {
        driver = driverInstance;
    }

    public static WebDriver getDriver() {
        return driver;
    }
}