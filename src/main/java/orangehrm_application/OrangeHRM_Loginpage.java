package orangehrm_application;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OrangeHRM_Loginpage {
    WebDriver driver;


    public OrangeHRM_Loginpage(WebDriver driver){
        this.driver = driver;
    }


    public void enterUserNamePassword(String un,String pw){
        WebElement user= driver.findElement(By.xpath(OrangeHrm_Web_elements.userName));
        user.sendKeys(un);


        WebElement pwd = driver.findElement(By.xpath(OrangeHrm_Web_elements.passWord));
        pwd.sendKeys(pw);
    }


    public void clickLoginButton()throws InterruptedException{
        driver.findElement(By.xpath(OrangeHrm_Web_elements.loginButton)).click();
        Thread.sleep(5000);
    }


    public boolean dashboardDisplay(){
        boolean ds = driver.findElement(By.xpath(OrangeHrm_Web_elements.dashboard)).isDisplayed();
        return  ds;
    }
}
