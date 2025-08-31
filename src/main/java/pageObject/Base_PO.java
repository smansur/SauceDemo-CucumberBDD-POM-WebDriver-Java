package pageObject;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.GlobalVars;
import java.time.Duration;

public class Base_PO {
    public Base_PO(){
        PageFactory.initElements(getDriver(), this);
    }

    public WebDriver getDriver(){
        return driver.DriverFactory.getDriver();
    }

    public static String randomNumber(int num){
        return RandomStringUtils.randomNumeric(num);
    }

    public static String randomText(int num){
        return RandomStringUtils.randomAlphanumeric(num);
    }

    public void navigateToUrl(String url){
        try {
            getDriver().navigate().to(url);
            Thread.sleep(1000);
        }catch (Exception e){
            System.out.println(e.toString());
        }
    }

    public void sendKey(WebElement element, String text){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(GlobalVars.waitSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(element)).sendKeys(text);
    }

    public void waitForElementAndClick(WebElement element){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(GlobalVars.waitSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public void waitForPageToLoad(WebElement element, String url){
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(GlobalVars.waitSeconds));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        Assert.assertEquals(getDriver().getCurrentUrl(), url);
    }

}
