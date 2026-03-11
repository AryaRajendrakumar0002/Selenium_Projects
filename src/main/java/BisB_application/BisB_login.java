package BisB_application;

import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BisB_login {

    WebDriver driver;
    public BisB_login(WebDriver driver){
         this.driver = driver;
    }

    //Bisb login method
    public void login(String Bun,String Bpw) {

        WebElement Retailuser = driver.findElement(By.xpath(BisB_WebElements.retailuserName));
        Retailuser.sendKeys(Bun);

        WebElement Retailpwd = driver.findElement(By.xpath(BisB_WebElements.retailpassword));
        Retailpwd.sendKeys(Bpw);

        driver.findElement(By.xpath(BisB_WebElements.bisbsignInButton)).click();
        driver.findElement(By.xpath(BisB_WebElements.bisbproceedsignIn)).click();

    }

    public boolean verifyDashboard(){
        boolean loginStatus = driver.findElement(By.xpath(BisB_WebElements.dashboard)).isDisplayed();
        return  loginStatus;
    }




}
