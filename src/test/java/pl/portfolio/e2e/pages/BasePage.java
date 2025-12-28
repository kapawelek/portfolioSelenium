package pl.portfolio.e2e.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final String baseUrl;

    protected BasePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String getCurrentPath() {
        try {
            URI uri = URI.create(driver.getCurrentUrl());
            return uri.getPath();
        } catch (IllegalArgumentException e) {
            return driver.getCurrentUrl();
        }
    }
}
