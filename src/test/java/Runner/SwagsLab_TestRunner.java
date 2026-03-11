package Runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"src/test/resources/features/SwagsLab.feature"},

        glue = {"Stepdefinition"},
        tags =" @TC_004",

        dryRun = false,
        monochrome = true)

public class SwagsLab_TestRunner extends AbstractTestNGCucumberTests {

}
