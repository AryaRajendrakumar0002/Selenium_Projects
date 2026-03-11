package Stepdefinition;

import BisB_application.BisB_login;
import GenericFunctions.GenericMethods;
import SwagsLab_application.SwagsHomePage;
import SwagsLab_application.SwagsProductPage;
import WebDriverFactory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class SwagsLab_StepDefclass {
        WebDriver driver;
        SwagsHomePage shp;
        SwagsProductPage Spp;
        GenericMethods gf;
        DriverFactory bs;

        public SwagsLab_StepDefclass(DriverFactory driverFactory){
            driver = driverFactory.browserSetUp("chrome");
            //driver = driverFactory.initDriver();
            Spp = new SwagsProductPage(driver);
            shp = new SwagsHomePage(driver);
            gf = new GenericMethods(driver);
            bs = new DriverFactory();
        }

    @Given("user will navigate to the url {string}")
    public void user_will_navigate_to_the_url(String string) {
        // Write code here that turns the phrase above into concrete actions
        gf.navigaton(string);
        //bs.initDriver();
    }

    @Then("user checks whether the logo,loginbutton and robot image is displayed or not")
    public void userChecksWhetherTheLogoLoginbuttonAndRobotImageIsDisplayedOrNot() {
        Assert.assertTrue(shp.SwagsLogoDisplayHomepage(),"Logo is not displayed,Test case Failed!!");
        Assert.assertTrue(shp.SwagsRobotImgDisplayHomepage(),"RobotImage is not displayed,Test case Failed!!");
        Assert.assertTrue(shp.SwagsLoginBtnDisplayHomePage(),"Login button is not displayed,Test case failed");
    }

    @Then("user closes the browser")
    public void userClosesTheBrowser() {
            driver.quit();
    }

//    @Then("user enters  Swagsusername <{string}> and Swagspassword <{string}>")
//    public void userEntersSwagsusernameAndSwagspassword(String Sus, String spw) {
//            Assert.assertTrue(shp.SwagsLogin(Sus,spw),"Product widget is not located,Login Failed!!");
//    }

    @And("user checks the logo after successful login")
    public void userChecksTheLogoAfterSuccessfulLogin() throws InterruptedException {
            Assert.assertTrue(Spp.swagsLogoDisplay(),"Logo is not visible,Test case failed!!");
    }


    @Then("user checks the visibility of hamburger menu")
    public void userChecksTheVisibilityOfHamburgerMenu() throws InterruptedException {

            //Thread.sleep(4000);
             Assert.assertTrue(Spp.swagsHamburgerMenuDisplay(),"Hamburger Menu is not displayed,Testcase failed!!");

    }

    @Then("user enters  Swagsusername {string} and Swagspassword {string}")
    public void user_enters_swagsusername_and_swagspassword(String username, String password) {
        // Write code here that turns the phrase above into concrete actions
        Assert.assertTrue(shp.SwagsLogin(username,password),"Product widget is not located,Login Failed!!");
        throw new io.cucumber.java.PendingException();
    }



}
