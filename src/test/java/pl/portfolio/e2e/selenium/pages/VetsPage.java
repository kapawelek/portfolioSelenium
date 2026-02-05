package pl.portfolio.e2e.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;

public class VetsPage extends BasePage {

    private final By saveVetBtn = By.xpath("//button[normalize-space()='Save Vet'] | //a[normalize-space()='Save Vet']");
    private final By addVetBtn = By.xpath("//button[normalize-space()='Add Vet'] | //a[normalize-space()='Add Vet']");
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By vetsTable = By.tagName("table");

    public VetsPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(baseUrl + "/vets");
        wait.until(ExpectedConditions.visibilityOfElementLocated(vetsTable));
    }

    public void addVet(String firstName, String lastName) {
        wait.until(ExpectedConditions.elementToBeClickable(addVetBtn)).click();
        fillVetForm(firstName, lastName);
        wait.until(ExpectedConditions.elementToBeClickable(saveVetBtn)).click();
        wait.until(ExpectedConditions.urlContains("/vets"));
    }

    public void clickAddVetBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(addVetBtn)).click();
    }

    public void fillVetForm(String firstName, String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);

        driver.findElement(lastNameInput).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);
    }

    public boolean isVetPresent(String fullName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(vetsTable));
        String xpath = String.format("//td[contains(text(), '%s')]", fullName);
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    public void editVet(String oldFullName, String newFirstName) {
        String editXpath = String.format("//tr[td[contains(text(), '%s')]]//button[contains(text(), 'Edit Vet')]", oldFullName);

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(editXpath))).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).clear();
        driver.findElement(firstNameInput).sendKeys(newFirstName);

        wait.until(ExpectedConditions.elementToBeClickable(saveVetBtn)).click();
        wait.until(ExpectedConditions.urlContains("/vets"));
    }

    public boolean isSaveButtonEnabled() {
        return driver.findElement(saveVetBtn).isEnabled();
    }

    public void enterFirstName(String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));
        el.clear();
        el.sendKeys(text);
        driver.findElement(By.tagName("h2")).click();
    }

    public void enterLastName(String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNameInput));
        el.clear();
        el.sendKeys(text);
        driver.findElement(By.tagName("h2")).click();
    }

    public boolean isFirstNameInvalid() {
        return Objects.requireNonNull(driver.findElement(firstNameInput).getAttribute("class")).contains("ng-invalid");
    }

    public boolean isLastNameInvalid() {
        return Objects.requireNonNull(driver.findElement(lastNameInput).getAttribute("class")).contains("ng-invalid");
    }
}