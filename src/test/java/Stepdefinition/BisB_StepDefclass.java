package Stepdefinition;

import BisB_application.BisB_login;
import GenericFunctions.GenericMethods;
import WebDriverFactory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import orangehrm_application.OrangeHRM_Loginpage;
import org.openqa.selenium.WebDriver;

public class BisB_StepDefclass {
    WebDriver driver;
    BisB_login bl;
    GenericMethods gf;
    DriverFactory bs;

    public BisB_StepDefclass(DriverFactory driverFactory){
        driver = driverFactory.browserSetUp("chrome");
        bl = new BisB_login(driver);
        gf = new GenericMethods(driver);
        bs = new DriverFactory();
    }

    @Given("user navigates to url {string}")
    public void user_navigates_to_url(String string) {
        gf = new GenericMethods(driver);
        bl = new BisB_login(driver);
        gf.navigaton(string);
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("user enters  username <{string}> and password <{string}>")
    public void userEntersUsernameAndPassword(String arg0, String arg1) {


    }


//    @When("user enters  username <{string}> and password <{string}>")
//    public void userEntersUsernameAndPassword(String Bun, String Bpw) {
//
//
//    }
//
//    @Then("user clicks on loginbutton of BisB login page")
//    public void userClicksOnLoginbuttonOfBisBLoginPage() {
//    }
}

