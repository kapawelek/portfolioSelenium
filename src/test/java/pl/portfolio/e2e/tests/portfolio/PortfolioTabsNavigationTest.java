package pl.portfolio.e2e.tests.portfolio;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pl.portfolio.e2e.core.BaseTest;
import pl.portfolio.e2e.pages.PortfolioBar;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Portfolio navigation")
@Feature("Top portfolio tabs")
@ExtendWith(AllureJunit5.class)
class PortfolioTabsNavigationTest extends BaseTest {

    @Test
    @DisplayName("User can navigate between Portfolio tabs")
    @Tag("smoke")
    @Tag("ui_only")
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
