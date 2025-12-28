package pl.portfolio.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class OwnersPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By ownersTable      = By.id("ownersTable");
    private final By lastNameInput    = By.id("lastName");
    private final By findOwnerButton  = By.cssSelector("button[type='submit']");
    private final By ownerLinks       = By.cssSelector("#ownersTable tbody tr td a");

    public OwnersPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public boolean isLoaded() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(ownersTable)
        ) != null;
    }

    public OwnersPage searchByLastName(String lastName) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(lastNameInput)
        );
        input.clear();
        input.sendKeys(lastName);

        driver.findElement(findOwnerButton).click();
        return this;
    }

    public List<String> getOwnerNames() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ownersTable));
        return driver.findElements(ownerLinks)
                .stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}
