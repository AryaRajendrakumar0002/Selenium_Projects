package Extent_report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v125.page.model.Screenshot;

import java.io.File;

public class extent_report_class {
     static WebDriver driver;

    public static void main(String[] args) {

        ExtentReports extentReports = new ExtentReports();
        File file = new File("C:\\Users\\AryaRajendrakumar\\IdeaProjects\\Cucumber\\extentreport.html");
        ExtentSparkReporter extentSparkReporter = new ExtentSparkReporter(file);
        extentReports.attachReporter(extentSparkReporter);

        driver= new ChromeDriver();
        driver.get("https://www.netflix.com/in/");
        driver.manage().window().maximize();

        extentReports.createTest("test1","Test1 description").info("For first test case").addScreenCaptureFromBase64String("");

    }

}
