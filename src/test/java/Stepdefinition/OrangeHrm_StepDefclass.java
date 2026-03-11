package Stepdefinition;


import GenericFunctions.GenericMethods;
import WebDriverFactory.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import orangehrm_application.OrangeHRM_Loginpage;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class OrangeHrm_StepDefclass {
    WebDriver driver;
    OrangeHRM_Loginpage lg;
    GenericMethods gf;
    DriverFactory bs;

    public OrangeHrm_StepDefclass(DriverFactory driverFactory){
        driver = driverFactory.browserSetUp("chrome");
        lg = new OrangeHRM_Loginpage(driver);
        gf = new GenericMethods(driver);
        bs = new DriverFactory();

    }
//    @Then("user navigate into url {string}")

    /// /    public void user_navigate_into_url(String string) {
    /// /        driver = bs.browserSetUp("chrome");
    /// /        gf.navigaton(string);
    /// /        //lg.enterUserNamePassword("Admin","admin123");
    /// /        //lg.clickLoginButton();
    /// /    }

//    @When("user enters valid username {string} and password {string}")
//    public void userEntersValidUsernameAndPassword(String un, String pw) {
//        lg.enterUserNamePassword(un,pw);
//    }

    @Then("user clicks on loginbutton")
    public void userClicksOnLoginbutton()throws InterruptedException {
        lg.clickLoginButton();
    }

    @Given("user navigates into url {string}")
    public void userNavigatesIntoUrl(String string) {
//        DriverFactory df = new DriverFactory();
//        driver = df.browserSetUp("chrome");

        gf.navigaton(string);
    }

    @And("checks whether the dashboard widget is visible or not")
    public void chechksWhetherTheDashboardWidgetIsVisibleOrNot() {
        Assert.assertTrue(lg.dashboardDisplay(),"Dashboard is not displayed , login Failed!!");

    }

    @When("user enters valid username <{string}> and password <{string}>")
    public void userEntersValidUsernameAndPassword(String un, String pw) {
        lg.enterUserNamePassword(un,pw);
    }


    @Then("user close the browser")
    public void userCloseTheBrowser() {
        gf.closeBrowser();
        //driver.quit();
    }
}
