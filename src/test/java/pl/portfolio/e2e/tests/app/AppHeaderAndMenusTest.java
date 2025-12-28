package pl.portfolio.e2e.tests.app;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pl.portfolio.e2e.core.BaseTest;
import pl.portfolio.e2e.pages.AppMainMenu;
import pl.portfolio.e2e.pages.PortfolioBar;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Application")
@Feature("Layout and menus")
@ExtendWith(AllureJunit5.class)
class AppHeaderAndMenusTest extends BaseTest {

    @Test
    @DisplayName("Portfolio bar and main menu are visible on Application tab")
    @Tag("smoke")
    @Tag("ui_only")
    void portfolioBarAndMainMenuVisibleOnApplicationTab() {
        PortfolioBar portfolioBar = new PortfolioBar(driver, wait);
        portfolioBar.openApplicationTab();

        AppMainMenu appMainMenu = new AppMainMenu(driver, wait);

        assertTrue(portfolioBar.isVisible(), "Portfolio top bar should be visible");
        assertTrue(appMainMenu.isMainMenuVisible(), "App menu bar should be visible");

        portfolioBar.openAboutTab();

        assertTrue(portfolioBar.isVisible(), "Portfolio top bar should be visible");
        assertFalse(appMainMenu.isMainMenuVisible(), "App menu bar shouldn't be visible at about subpage");
    }
}
