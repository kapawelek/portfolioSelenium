package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseCrudTest;
import pl.portfolio.e2e.selenium.pages.OwnersPage;

@Feature("Owners CRUD")
public class OwnersCrudTest extends BaseCrudTest {

    @Test
    @Description("Should add a new owner successfully")
    void addOwnerTest() {
        OwnersPage ownersPage = new OwnersPage(driver);
        ownersPage.open();
        ownersPage.clickAddOwner();

        String lastName = "Test";

        ownersPage.fillOwnerForm("John", lastName, "Street 1", "Warsaw", "0123456789");
        ownersPage.submitForm();

        Assertions.assertTrue(ownersPage.isOwnerPresent(lastName), "Owner should be present in the list");
    }
}