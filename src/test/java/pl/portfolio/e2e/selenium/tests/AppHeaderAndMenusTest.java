package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseTest;
import pl.portfolio.e2e.selenium.pages.AppMainMenuBar;
import pl.portfolio.e2e.selenium.pages.PortfolioBar;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Portfolio page navigation")
class AppHeaderAndMenusTest extends BaseTest {

    @Test
    @Description("Portfolio bar and main menu are visible on Application tab")
    void portfolioBarAndMainMenuVisibleOnApplicationTab() {
        PortfolioBar portfolioBar = new PortfolioBar(driver, wait);
        portfolioBar.openApplicationTab();

        AppMainMenuBar appMainMenuBar = new AppMainMenuBar(driver, wait);

        assertTrue(portfolioBar.isVisible(), "Portfolio top bar should be visible");
        assertTrue(appMainMenuBar.isMainMenuVisible(), "App menu bar should be visible");

        portfolioBar.openAboutTab();

        assertTrue(portfolioBar.isVisible(), "Portfolio top bar should be visible");
        assertFalse(appMainMenuBar.isMainMenuVisible(), "App menu bar shouldn't be visible at about subpage");
    }
}
