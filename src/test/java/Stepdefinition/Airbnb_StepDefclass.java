package Stepdefinition;

import Airbnb_application.AirbnbHomePage;
import GenericFunctions.GenericMethods;
import SwagsLab_application.SwagsHomePage;
import SwagsLab_application.SwagsProductPage;
import WebDriverFactory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import orangehrm_application.OrangeHRM_Loginpage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class Airbnb_StepDefclass {
    WebDriver driver;
    AirbnbHomePage AHP;
    GenericMethods gf;
    DriverFactory bs;

    public Airbnb_StepDefclass(DriverFactory driverFactory){
        driver = driverFactory.browserSetUp("chrome");
        gf = new GenericMethods(driver);
        AHP = new AirbnbHomePage(driver);
        bs = new DriverFactory();
    }

    //air_001
    @Then("checks whether the airbnb logo is displayed or not")
    public void checksWhetherTheAirbnbLogoIsDisplayedOrNot() {
        Assert.assertTrue(AHP.airLogoVerification(),"Logo is not displayed on airbnb Homeoage");

    }

    @Given("user navigates into url{string}")
    public void userNavigatesIntoUrl(String string) {
        gf.navigaton(string);
    }

  //air_002
    @Then("user verifies the visibility of search button")
    public void userVerifiesTheVisibilityOfSearchButton() {
        Assert.assertTrue(AHP.airbnbsearchButtonVerification());

    }

    @When("the popup come it should handle successfully")
    public void thePopupComeItShouldHandleSuccessfully() {
        AHP.gotItpopUp();
    }

    //air_003
    @Then("user verifies the visibility of services and experiences navigation bars and their clickability")
    public void userVerifiesTheVisibilityOfServicesAndExperiencesNavigationBarsAndTheirClickability() {
        AHP.navigationBarClickabilityCheck();
        Assert.assertTrue(AHP.experiencesNavigationBar());
        Assert.assertTrue(AHP.airbnbHomeNavigationBar());
        Assert.assertTrue(AHP.servicesNavigationBar());
    }
}

