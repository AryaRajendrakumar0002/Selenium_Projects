package SwagsLab_application;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SwagsHomePage {
    WebDriver driver;

    public SwagsHomePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean SwagsLogoDisplayHomepage() {
        boolean status = driver.findElement(By.xpath(SwagsLab_WebElements.SwagsLogo)).isDisplayed();
        return status;

    }

    public boolean SwagsRobotImgDisplayHomepage() {
        boolean result = driver.findElement(By.xpath(SwagsLab_WebElements.SwagsRobot)).isDisplayed();
        return result;
    }

    public boolean SwagsLoginBtnDisplayHomePage() {
        boolean end = driver.findElement(By.xpath(SwagsLab_WebElements.SwagsLoginBtn)).isDisplayed();
        return end;
    }


    public boolean SwagsLogin(String Sus, String Spw) {
        driver.findElement(By.xpath(SwagsLab_WebElements.SwagsUsername)).sendKeys(Sus);
        driver.findElement(By.xpath(SwagsLab_WebElements.SwagsPassword)).sendKeys(Spw);
        driver.findElement(By.xpath(SwagsLab_WebElements.SwagsLoginBtn)).click();
        boolean status = driver.findElement(By.xpath(SwagsLab_WebElements.SwagsProducts)).isDisplayed();

        return status;

 }

}




