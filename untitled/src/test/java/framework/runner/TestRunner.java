package framework.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;


@CucumberOptions(


        features = "src/main/resources/features",
        glue = "framework",
        plugin = {"pretty", "html:target/cucumber-report.html"},
        tags= "@LoginToFlipKart"
)
public class TestRunner extends AbstractTestNGCucumberTests{

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }

}
