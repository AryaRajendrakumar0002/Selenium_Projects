package GenericFunctions;

import org.openqa.selenium.WebDriver;

public class GenericMethods {

    WebDriver driver;

    public GenericMethods(WebDriver driver) {
        this.driver = driver;
    }

    public String navigaton(String url){
        driver.get(url);
        driver.manage().window().maximize();
        return url;
    }

    public void closeBrowser(){
        driver.quit();
    }

}
