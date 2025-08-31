package stepDefinition.base;

import io.cucumber.java.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import static driver.DriverFactory.getDriver;
import static driver.DriverFactory.quitDriver;

public class Base_Hook {
    static WebDriver driver;
    @BeforeAll
    public static void setupBrowser(){
        driver= getDriver();
    }
    @After
    public void tearDown(){

    }
    @AfterStep
    public void takeScreenShot(Scenario scenario){
        if(scenario.isFailed()){
            String fileName = String.valueOf(System.currentTimeMillis()).toString()+".png";
            TakesScreenshot screenshot = (TakesScreenshot) getDriver();
            byte[] file = screenshot.getScreenshotAs(OutputType.BYTES);
            scenario.attach(file, "image/png", fileName);
        }
    }
   @AfterAll
    public static void tearDownBrowser(){
       quitDriver();
   }
}
