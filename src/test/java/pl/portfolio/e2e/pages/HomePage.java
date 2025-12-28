package pl.portfolio.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final TopBar top;

    private final By springLogo = By.cssSelector("img[alt='Angular']");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait   = wait;
        this.top    = new TopBar(driver, wait);
    }

    public TopBar top() {
        return top;
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(springLogo)) != null;
    }
}
