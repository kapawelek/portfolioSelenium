package pl.portfolio.e2e.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class SpecialtiesPage extends BasePage {

    private final By addSpecialtyBtn = By.xpath("//button[normalize-space()='Add']");
    private final By nameInput = By.id("name");
    private final By saveBtn = By.xpath("//button[normalize-space()='Save']");
    private final By updateBtn = By.xpath("//button[normalize-space()='Update']");
    private final By specialtiesTable = By.tagName("table");
    private final By specialtyInputs = By.cssSelector("table input");

    public SpecialtiesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(baseUrl + "/specialties");
        wait.until(ExpectedConditions.visibilityOfElementLocated(specialtiesTable));
    }

    public void addSpecialty(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(addSpecialtyBtn)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).clear();
        driver.findElement(nameInput).sendKeys(name);

        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(nameInput));
        waitForSpecialtyPresence(name);
    }

    public boolean isSpecialtyPresent(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(specialtiesTable));
        return getSpecialtyInputs().stream()
                .anyMatch(el -> name.equalsIgnoreCase(el.getAttribute("value")));
    }

    public void deleteSpecialty(String name) {
        WebElement row = findRowBySpecialtyName(name);
        WebElement deleteBtn = row.findElement(By.xpath(".//button[normalize-space()='Delete']"));
        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();

        wait.until(d -> !isSpecialtyPresent(name));
    }

    public void editSpecialty(String oldName, String newName) {
        WebElement row = findRowBySpecialtyName(oldName);
        WebElement editBtn = row.findElement(By.xpath(".//button[normalize-space()='Edit']"));
        wait.until(ExpectedConditions.elementToBeClickable(editBtn)).click();

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));

        wait.until(ExpectedConditions.attributeToBe(nameInput, "value", oldName));

        input.clear();

        input.sendKeys(newName);
        wait.until(ExpectedConditions.elementToBeClickable(updateBtn)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(nameInput));
        wait.until(d -> !isSpecialtyPresent(oldName));
        waitForSpecialtyPresence(newName);
    }

    private WebElement findRowBySpecialtyName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(specialtiesTable));

        List<WebElement> inputs = getSpecialtyInputs();

        for (WebElement input : inputs) {
            String value = input.getAttribute("value");
            if (value != null && value.equalsIgnoreCase(name)) {
                return input.findElement(By.xpath("./ancestor::tr"));
            }
        }
        throw new AssertionError("Specialty not found in table: " + name);
    }

    private List<WebElement> getSpecialtyInputs() {
        return driver.findElements(specialtyInputs);
    }

    private void waitForSpecialtyPresence(String name) {
        wait.until(d -> getSpecialtyInputs().stream()
                .anyMatch(el -> name.equalsIgnoreCase(el.getAttribute("value"))));
    }
}