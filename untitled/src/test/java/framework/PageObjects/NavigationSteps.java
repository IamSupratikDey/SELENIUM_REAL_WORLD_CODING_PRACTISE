package framework.PageObjects;

import framework.driver.DriverManager;
import framework.utils.ConfigReader;
import org.openqa.selenium.WebDriver;

public class NavigationSteps {

    protected WebDriver driver;

    public NavigationSteps() {
        this.driver = DriverManager.getDriver();
    }

    public void openApplication() {
        driver.get(ConfigReader.get("base.url"));
    }
}
