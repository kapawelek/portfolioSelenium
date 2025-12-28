package pl.portfolio.e2e.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pl.portfolio.e2e.config.TestConfig;

import java.time.Duration;

public final class DriverFactory {

    private DriverFactory() {}

    public static WebDriver createChrome() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.addArguments(
                "--disable-notifications",
                "--remote-allow-origins=*"
        );
        if (TestConfig.headless()) {
            options.addArguments("--headless=new", "--disable-gpu", "--window-size=1920,1080");
        } else {
            options.addArguments("--start-maximized");
        }

        ChromeDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0)); // tylko explicit wait!
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        return driver;
    }
}