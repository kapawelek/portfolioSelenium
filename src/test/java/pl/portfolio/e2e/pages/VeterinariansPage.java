package pl.portfolio.e2e.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class VeterinariansPage {

    private final WebDriver driver;
    private final By vetsTable = By.cssSelector("table.table");

    public VeterinariansPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isLoaded(org.openqa.selenium.support.ui.WebDriverWait wait) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(vetsTable)) != null;
    }
}
