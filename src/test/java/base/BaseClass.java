package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import utils.ConfigReader;

public class BaseClass {
    public static WebDriver driver;

    public static void initDriver() {
        String browser = ConfigReader.getProperty("browser");
        if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
        long wait = Long.parseLong(ConfigReader.getProperty("implicitWait"));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(wait));
        driver.get(ConfigReader.getProperty("url"));
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}