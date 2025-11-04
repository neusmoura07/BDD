package test.java.bank.support;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverManager {

    private static WebDriver driver;

    public static void startDriver() {

        driver = new FirefoxDriver();
    }

    public static void closeDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Page Objects vão chamar este método para pegar o driver
    public static WebDriver getDriver() {
        if (driver == null) {
            startDriver();
        }
        return driver;
    }
}