package framework.hooks;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
public class Hooks {


    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        DriverManager.initDriver(browser);
    }

    @After
    public void tearDown() {
        DriverManager.quitDriver();
    }

}
