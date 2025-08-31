package driver;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class DriverFactory {
    private static ThreadLocal<WebDriver> webDriver = new ThreadLocal<>();

    public static WebDriver getDriver(){
        if(webDriver.get() == null){
            webDriver.set(createDriver());
        }
        return webDriver.get();
    }

    private static WebDriver createDriver() {
        WebDriver driver = null;
        String browser = "";
        String browserTypeRemoveValue = System.getProperty("browserType"); //to read the jenkins browser type build parameter
        try{
            if(browserTypeRemoveValue==null || browserTypeRemoveValue.isEmpty()) {
                File file = new File(System.getProperty("user.dir") + "/src/main/java/properties/config.properties");
                FileInputStream fis = new FileInputStream(file);
                Properties props = new Properties();
                props.load(fis);
                browser = props.getProperty("browser");
            }else{
                browser = browserTypeRemoveValue;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        switch (browser){
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                options.addArguments("--start-maximized");
                driver = new ChromeDriver(options);
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
                options.addArguments("--start-maximized");
                driver = new FirefoxDriver(options);
            }
        }

        return driver;
    }
    public static void quitDriver(){
        webDriver.get().quit();
        webDriver.remove();
    }
}
