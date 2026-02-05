package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseTest;
import pl.portfolio.e2e.selenium.pages.VetsPage;

@Feature("Vets Form Validation")
public class VetsFormTest extends BaseTest {

    @Test
    @Description("Should validate inputs and disable save button for invalid data")
    void vetFormValidationTest() {
        VetsPage vetsPage = new VetsPage(driver);
        vetsPage.open();

        vetsPage.clickAddVetBtn();
        Assertions.assertFalse(vetsPage.isSaveButtonEnabled(), "Save button should be disabled initially");

        vetsPage.enterFirstName("000");
        Assertions.assertTrue(vetsPage.isFirstNameInvalid(), "First Name should be invalid (may only consist of letters)");
        Assertions.assertFalse(vetsPage.isSaveButtonEnabled(), "Save button should be disabled");

        vetsPage.enterLastName("000");
        Assertions.assertTrue(vetsPage.isLastNameInvalid(), "Last Name should be invalid (may only consist of letters)");
        Assertions.assertFalse(vetsPage.isSaveButtonEnabled(), "Save button should be disabled");

        vetsPage.enterFirstName("");
        Assertions.assertTrue(vetsPage.isFirstNameInvalid(), "First Name should be invalid (can't be empty)");
        Assertions.assertFalse(vetsPage.isSaveButtonEnabled(), "Save button should be disabled");

        vetsPage.enterLastName("");
        Assertions.assertTrue(vetsPage.isLastNameInvalid(), "Last Name should be invalid (can't be empty)");
        Assertions.assertFalse(vetsPage.isSaveButtonEnabled(), "Save button should be disabled");

        vetsPage.fillVetForm("ValidDoctor", "House");
        Assertions.assertTrue(vetsPage.isSaveButtonEnabled(), "Save button should be enabled");
    }
}