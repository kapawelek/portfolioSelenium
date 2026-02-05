package pl.portfolio.e2e.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

public class PetTypesPage extends BasePage {

    private final By addBtn = By.xpath("//button[normalize-space()='Add']");
    private final By nameInput = By.id("name");
    private final By saveBtn = By.xpath("//button[normalize-space()='Save']");
    private final By updateBtn = By.xpath("//button[normalize-space()='Update']");
    private final By table = By.id("pettypes");
    private final By petTypeInputs = By.cssSelector("table#pettypes input[name='pettype_name']");

    public PetTypesPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(baseUrl + "/pettypes");
        wait.until(ExpectedConditions.visibilityOfElementLocated(table));
    }

    public void addPetType(String name) {
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput)).sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(nameInput));
        waitForPetTypePresence(name);
    }

    public boolean isPetTypePresent(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(table));
        return getPetTypeInputs().stream()
                .anyMatch(el -> name.equalsIgnoreCase(el.getAttribute("value")));
    }

    public void deletePetType(String name) {
        WebElement row = findRowByPetTypeName(name);
        WebElement deleteBtn = row.findElement(By.xpath(".//button[normalize-space()='Delete']"));
        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();

        wait.until(d -> !isPetTypePresent(name));
    }

    public void editPetType(String oldName, String newName) {
        WebElement row = findRowByPetTypeName(oldName);
        WebElement editBtn = row.findElement(By.xpath(".//button[normalize-space()='Edit']"));
        wait.until(ExpectedConditions.elementToBeClickable(editBtn)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(updateBtn));
        WebElement formInput = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));

        wait.until(ExpectedConditions.attributeToBe(nameInput, "value", oldName));

        formInput.clear();
        formInput.sendKeys(newName);

        wait.until(ExpectedConditions.elementToBeClickable(updateBtn)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(nameInput));
        wait.until(d -> !isPetTypePresent(oldName));
        waitForPetTypePresence(newName);
    }

    private WebElement findRowByPetTypeName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(table));

        List<WebElement> inputs = getPetTypeInputs();

        for (WebElement input : inputs) {
            String value = input.getAttribute("value");
            if (value != null && value.equalsIgnoreCase(name)) {
                return input.findElement(By.xpath("./ancestor::tr"));
            }
        }
        throw new AssertionError("Pet type not found in table: " + name);
    }

    private List<WebElement> getPetTypeInputs() {
        return driver.findElements(petTypeInputs);
    }

    private void waitForPetTypePresence(String name) {
        wait.until(d -> getPetTypeInputs().stream()
                .anyMatch(el -> name.equalsIgnoreCase(el.getAttribute("value"))));
    }
}