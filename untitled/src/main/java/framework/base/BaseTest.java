package framework.base;

import framework.driver.DriverManager;
import org.openqa.selenium.WebDriver;


public class BaseTest {

    protected WebDriver driver;

    public void setUp(String browser) {
        DriverManager.initDriver(browser);
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();
    }

    public void tearDown() {
        DriverManager.quitDriver();
    }
}
