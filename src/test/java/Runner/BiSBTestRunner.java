package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;



    @CucumberOptions(features = {"src/test/resources/features/BisB.feature"},

            glue = {"Stepdefinition"},
            dryRun = false,
            monochrome = true)
    public class BiSBTestRunner extends AbstractTestNGCucumberTests {


    }

