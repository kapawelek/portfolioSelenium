package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseTest;
import pl.portfolio.e2e.selenium.pages.AppMainMenuBar;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Application navigation")
class MainMenuNavigationTest extends BaseTest {

    @Test
    @Description("User can navigate through main app menu")
    void shouldNavigateThroughMainMenu() {
        driver.get(baseUrl + "/app");
        AppMainMenuBar appMainMenuBar = new AppMainMenuBar(driver, wait);

        appMainMenuBar.openHome();
        assertTrue(getCurrentPath().endsWith("/app"),
                "Home URL should contain '/app'");

        appMainMenuBar.openOwnersSearch();
        assertTrue(getCurrentPath().endsWith("/owners"),
                "Owners search URL should contain '/owners'");

        appMainMenuBar.openOwnersAddNew();
        assertTrue(getCurrentPath().endsWith("/owners/add"),
                "Owners add new URL should contain '/owners/add'");

        appMainMenuBar.openVetsAll();
        assertTrue(getCurrentPath().endsWith("/vets"),
                "Vets list URL should contain '/vets'");

        appMainMenuBar.openVetsAddNew();
        assertTrue(getCurrentPath().endsWith("/vets/add"),
                "Vets add new URL should contain '/vets/add'");

        appMainMenuBar.openPetTypes();
        assertTrue(getCurrentPath().endsWith("/pettypes"),
                "Pet types URL should contain '/pettypes'");

        appMainMenuBar.openSpecialties();
        assertTrue(getCurrentPath().endsWith("/specialties"),
                "Specialties URL should contain '/specialties'");
    }
}
