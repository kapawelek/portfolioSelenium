package pl.portfolio.e2e.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Objects;

public class OwnersPage extends BasePage {
    private final By addOwnerBtn = By.xpath("//button[normalize-space()='Add Owner']");
    private final By searchInput = By.cssSelector("input[type='search'], input[name='lastName']");
    private final By findOwnersBtn = By.xpath("//button[normalize-space()='Find Owner']");
    private final By ownersTable = By.cssSelector("table.table-striped");

    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By addressInput = By.id("address");
    private final By cityInput = By.id("city");
    private final By telephoneInput = By.id("telephone");
    private final By submitBtn = By.xpath("//button[@type='submit' and normalize-space() = 'Add Owner']");

    public OwnersPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(baseUrl + "/owners");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ownersTable));
    }

    public void clickAddOwner() {
        wait.until(ExpectedConditions.elementToBeClickable(addOwnerBtn)).click();
    }

    public void fillOwnerForm(String firstName, String lastName, String address, String city, String telephone) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput)).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);

        driver.findElement(lastNameInput).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);

        driver.findElement(addressInput).clear();
        driver.findElement(addressInput).sendKeys(address);

        driver.findElement(cityInput).clear();
        driver.findElement(cityInput).sendKeys(city);

        driver.findElement(telephoneInput).clear();
        driver.findElement(telephoneInput).sendKeys(telephone);
    }

    public void submitForm() {
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn)).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(submitBtn));
    }

    public boolean isOwnerPresent(String lastName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ownersTable));
        String xpath = String.format("//tr[td/a[contains(text(), '%s')]]", lastName);
        return !driver.findElements(By.xpath(xpath)).isEmpty();
    }

    public void searchOwner(String query) {
        if (!driver.findElements(searchInput).isEmpty()) {
            WebElement search = driver.findElement(searchInput);
            search.clear();
            search.sendKeys(query);
            wait.until(ExpectedConditions.elementToBeClickable(findOwnersBtn)).click();
        }
    }

    public boolean isSubmitButtonEnabled() {
        return driver.findElement(submitBtn).isEnabled();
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

    public void enterAddress(String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(addressInput));
        el.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        el.sendKeys(text);
        driver.findElement(By.tagName("h2")).click();
    }

    public void enterCity(String text) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(cityInput));
        el.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.BACK_SPACE);
        el.sendKeys(text);
        driver.findElement(By.tagName("h2")).click();
    }

    public void enterTelephone(String text) {
        WebElement el = driver.findElement(telephoneInput);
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

    public boolean isAddressInvalid() {
        return Objects.requireNonNull(driver.findElement(addressInput).getAttribute("class")).contains("ng-invalid");
    }

    public boolean isCityInvalid() {
        return Objects.requireNonNull(driver.findElement(cityInput).getAttribute("class")).contains("ng-invalid");
    }

    public boolean isTelephoneInvalid() {
        return Objects.requireNonNull(driver.findElement(telephoneInput).getAttribute("class")).contains("ng-invalid");
    }
}