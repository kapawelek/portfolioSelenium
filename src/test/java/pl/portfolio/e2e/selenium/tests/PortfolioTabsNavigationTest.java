package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseTest;
import pl.portfolio.e2e.selenium.pages.PortfolioBar;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Top portfolio tabs")
class PortfolioTabsNavigationTest extends BaseTest {

    @Test
    @Description("User can navigate between Portfolio tabs")
    void shouldNavigateBetweenPortfolioTabs() {
        PortfolioBar portfolioBar = new PortfolioBar(driver, wait);

        portfolioBar.openApplicationTab();
        assertTrue(getCurrentPath().contains("/app"),
                "Application tab URL should contain '/app'");

        portfolioBar.openAboutTab();
        assertTrue(getCurrentPath().contains("/about"),
                "About tab URL should contain '/about'");

        portfolioBar.openSeleniumTestsTab();
        assertTrue(getCurrentPath().contains("/selenium"),
                "Selenium tests tab URL should contain '/selenium'");

        portfolioBar.openIntegrationTestsTab();
        assertTrue(getCurrentPath().contains("/integration"),
                "Integration tests tab URL should contain '/integration'");

        portfolioBar.openApiTestsTab();
        assertTrue(getCurrentPath().contains("/api"),
                "API tests tab URL should contain 'api'");
    }
}
