package pl.portfolio.e2e.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AppMainMenuBar {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public AppMainMenuBar(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void openHome() {
        clickTopMenuItem("HOME", "/app");
    }

    public void openOwnersSearch() {
        clickDropDownItem("OWNERS", "SEARCH", "/owners");
    }

    public void openOwnersAddNew() {
        clickDropDownItem("OWNERS", "ADD NEW", "/owners/add");
    }

    public void openVetsAll() {
        clickDropDownItem("VETERINARIANS", "ALL", "/vets");
    }

    public void openVetsAddNew() {
        clickDropDownItem("VETERINARIANS", "ADD NEW", "/vets/add");
    }

    public void openPetTypes() {
        clickTopMenuItem("PET TYPES", "/pettypes");
    }

    public void openSpecialties() {
        clickTopMenuItem("SPECIALTIES", "/specialties");
    }

    public boolean isMainMenuVisible() {
        String xpath = "//nav[contains(@class,'navbar') and contains(@class,'navbar-default')]";
        return driver.findElements(By.xpath(xpath)).stream()
                .anyMatch(WebElement::isDisplayed);
    }

    private WebElement topMenuItem(String label) {
        String upper = label.toUpperCase();

        String xpath =
                "//nav[contains(@class,'navbar') and contains(@class,'navbar-default')]" +
                        "//a[contains(translate(normalize-space(.), " +
                        "'abcdefghijklmnopqrstuvwxyz', 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'), '" + upper + "')]";

        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
    }

    private void clickTopMenuItem(String label, String expectedPathFragment) {
        WebElement link = topMenuItem(label);
        link.click();

        if (expectedPathFragment != null && !expectedPathFragment.isEmpty()) {
            wait.until(ExpectedConditions.urlContains(expectedPathFragment));
        }
    }

    private void clickDropDownItem(String parentLabel, String itemLabel, String expectedPathFragment) {
        WebElement parent = topMenuItem(parentLabel);
        parent.click();

        String parentUpper = parentLabel.toUpperCase();
        String itemUpper = itemLabel.toUpperCase();

        String xpath =
                "//nav[contains(@class,'navbar') and contains(@class,'navbar-default')]" +
                        "//li[contains(@class,'dropdown') and " +
                        "     .//a[contains(translate(normalize-space(.), " +
                        "           'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'), '" + parentUpper + "')]]" +
                        "//a[contains(translate(normalize-space(.), " +
                        "      'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'), '" + itemUpper + "')]";

        WebElement item = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        item.click();

        if (expectedPathFragment != null && !expectedPathFragment.isEmpty()) {
            wait.until(ExpectedConditions.urlContains(expectedPathFragment));
        }
    }
}
