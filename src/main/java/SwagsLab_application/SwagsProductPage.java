package SwagsLab_application;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;

public class SwagsProductPage {
    WebDriver driver;
    WebDriverWait wait;

    public SwagsProductPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(50));
    }

    public boolean swagsLogoDisplay()throws InterruptedException{
        Thread.sleep(4000);
        boolean status = driver.findElement(By.xpath(SwagsLab_WebElements.appLogo)).isDisplayed();
        return  status;
    }

    public  boolean swagsHamburgerMenuDisplay()throws InterruptedException{
        try {
            WebElement eleEle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(SwagsLab_WebElements.HamburgerMenu)));
            return eleEle.isDisplayed();
        } catch (Exception e) {
            return false;
        }

        }

}
