package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseCrudTest;
import pl.portfolio.e2e.selenium.pages.OwnersPage;

@Feature("Owners Search")
public class OwnersSearchTest extends BaseCrudTest {

    @Test
    @Description("Should find an existing owner")
    void searchExistingOwnerTest() {
        OwnersPage ownersPage = new OwnersPage(driver);
        ownersPage.open();

        String uniqueLastName = "Test";
        ownersPage.clickAddOwner();
        ownersPage.fillOwnerForm("John", uniqueLastName, "Street 1", "Warsaw", "0123456789");
        ownersPage.submitForm();

        ownersPage.open();
        ownersPage.searchOwner(uniqueLastName);

        Assertions.assertTrue(ownersPage.isOwnerPresent(uniqueLastName), "Owner should be found in the list");
    }

    @Test
    @Description("Should not find a non-existing owner")
    void searchNonExistingOwnerTest() {
        OwnersPage ownersPage = new OwnersPage(driver);
        ownersPage.open();

        String fakeName = "NonExistingUser";
        ownersPage.searchOwner(fakeName);

        Assertions.assertFalse(ownersPage.isOwnerPresent(fakeName), "Non-existing owner should not be visible");
    }
}