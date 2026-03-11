package Airbnb_application;

import orangehrm_application.OrangeHrm_Web_elements;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AirbnbHomePage {
    WebDriver driver;
    WebDriverWait wait;

    public AirbnbHomePage(WebDriver driver){

        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

   //air_001
    public boolean airLogoVerification(){
       boolean status= driver.findElement(By.xpath(Airbnb_Webelements.airbnbLogo)).isDisplayed();
       return status;
    }

    //air_002
    public boolean airbnbsearchButtonVerification(){
        boolean status = driver.findElement(By.xpath(Airbnb_Webelements.airbnbSearchicon)).isDisplayed();
        return  status;
    }

    //air_003
    public boolean airbnbHomeNavigationBar(){
        boolean homestatus = driver.findElement(By.xpath(Airbnb_Webelements.home)).isDisplayed();
        return  homestatus;

    }

    public boolean servicesNavigationBar(){
        boolean servicesstatus =  driver.findElement(By.xpath(Airbnb_Webelements.service)).isDisplayed();
        return servicesstatus;

    }

    public boolean experiencesNavigationBar(){
        boolean experiences = driver.findElement(By.xpath(Airbnb_Webelements.experience)).isDisplayed();
        return experiences;
    }

    public void navigationBarClickabilityCheck(){
      WebElement services = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Airbnb_Webelements.service)));
       services.click();
        System.out.println("The Services bar clicked successfully");

        WebElement Experiences = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Airbnb_Webelements.experience)));
        Experiences.click();
        System.out.println("The Experiences bar clicked successfully");

    }

    public boolean gotItpopUp() {
        WebElement gotEle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(Airbnb_Webelements.gotIt)));
        if (gotEle.isDisplayed()) {
            gotEle.click();
            return true;
        }
        else {
            return false;

        }


    }
    }






