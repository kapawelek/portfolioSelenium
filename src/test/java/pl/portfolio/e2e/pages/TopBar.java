package pl.portfolio.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TopBar {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By ownersMenuButton =
            By.cssSelector("li.dropdown > a.dropdown-toggle");

    private final By ownersSearchLink =
            By.cssSelector("ul.dropdown-menu a[href='/owners']");

    public TopBar(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public OwnersPage goOwners() {
        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(ownersMenuButton));
        menu.click();

        WebElement search = wait.until(
                ExpectedConditions.elementToBeClickable(ownersSearchLink));
        search.click();

        return new OwnersPage(driver, wait);
    }
}