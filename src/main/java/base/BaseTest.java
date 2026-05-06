package base;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;

public class BaseTest {
    protected WebDriver driver;

    public void start() {
        String browser = ConfigReader.get("browser");
        driver = DriverFactory.initDriver(browser);
        driver.manage().window().maximize();

        driver.get(ConfigReader.get("baseURL"));
    }

    public void stop() {
        DriverFactory.quitDriver();
    }
}
