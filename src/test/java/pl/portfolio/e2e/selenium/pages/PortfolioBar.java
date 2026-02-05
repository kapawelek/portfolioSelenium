package pl.portfolio.e2e.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Objects;

public class PortfolioBar {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public PortfolioBar(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    private void clickTopTab(String path, String expectedUrlFragment) {
        By locator = By.xpath(
                String.format("//a[@routerlink='%s' or @href='%s']", path, path)
        );

        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(locator));
        link.click();

        if (expectedUrlFragment != null && !expectedUrlFragment.isEmpty()) {
            wait.until(ExpectedConditions.urlContains(expectedUrlFragment));
        }
    }

    public void openApplicationTab() {
        if (!Objects.requireNonNull(driver.getCurrentUrl()).contains("/app")) {
            clickTopTab("/app", "/app");
        }
    }

    public void openAboutTab() {
        clickTopTab("/about", "/about");
    }

    public void openSeleniumTestsTab() {
        clickTopTab("/selenium", "/selenium");
    }

    public void openIntegrationTestsTab() {
        clickTopTab("/integration", "/integration");
    }

    public void openApiTestsTab() {
        clickTopTab("/api", "/api");
    }

    public boolean isVisible() {
        By applicationTab = By.xpath(
                "//a[@href='/app' or normalize-space()='APLIKACJA']"
        );
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(applicationTab)
        );
        return element.isDisplayed();
    }
}
