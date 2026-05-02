package framework.steps;
import framework.base.BaseTest;
import framework.driver.DriverManager;
import framework.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import framework.utils.ConfigReader;
import framework.PageObjects.NavigationSteps;

public class LoginSteps   {
    WebDriver driver;
    LoginPage loginPage;

    @Given("user is on login page")
    public void openLoginPage() {
        NavigationSteps navigationSteps = new NavigationSteps();
       navigationSteps.openApplication();
    }

    @When("user logs in with username {string} and password {string}")
    public void login(String user, String pass) {
        loginPage.login(user, pass);
    }

}
