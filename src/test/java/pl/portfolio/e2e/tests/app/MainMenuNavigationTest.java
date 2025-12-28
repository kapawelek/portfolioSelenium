package pl.portfolio.e2e.tests.app;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.core.BaseTest;
import pl.portfolio.e2e.pages.AppMainMenu;

import static org.junit.jupiter.api.Assertions.assertTrue;

class MainMenuNavigationTest extends BaseTest {

    @Test
    @DisplayName("User can navigate through main app menu")
    @Tag("smoke")
    @Tag("ui_only")
    void shouldNavigateThroughMainMenu() {
        AppMainMenu appMainMenu = new AppMainMenu(driver, wait);

        appMainMenu.openHome();
        assertTrue(getCurrentPath().endsWith("/app"),
                "Home URL should contain '/app'");

        appMainMenu.openOwnersSearch();
        assertTrue(getCurrentPath().endsWith("/owners"),
                "Owners search URL should contain '/owners'");

        appMainMenu.openOwnersAddNew();
        assertTrue(getCurrentPath().endsWith("/owners/add"),
                "Owners add new URL should contain '/owners/add'");

        appMainMenu.openVetsAll();
        assertTrue(getCurrentPath().endsWith("/vets"),
                "Vets list URL should contain '/vets'");

        appMainMenu.openVetsAddNew();
        assertTrue(getCurrentPath().endsWith("/vets/add"),
                "Vets add new URL should contain '/vets/add'");

        appMainMenu.openPetTypes();
        assertTrue(getCurrentPath().endsWith("/pettypes"),
                "Pet types URL should contain '/pettypes'");

        appMainMenu.openSpecialties();
        assertTrue(getCurrentPath().endsWith("/specialties"),
                "Specialties URL should contain '/specialties'");
    }
}
