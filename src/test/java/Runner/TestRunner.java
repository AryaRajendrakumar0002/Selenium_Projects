package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.AfterClass;


@CucumberOptions(features = {"src/test/resources/features/orangehrmLogin.feature"},

        glue = {"Stepdefinition"},
        //tags ="@d1",
        dryRun = false,
        monochrome = true)

public class TestRunner extends AbstractTestNGCucumberTests {


}
