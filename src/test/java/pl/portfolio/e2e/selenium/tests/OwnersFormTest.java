package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseTest;
import pl.portfolio.e2e.selenium.pages.OwnersPage;

@Feature("Owners Form Validation")
public class OwnersFormTest extends BaseTest {

    @Test
    @Description("Should validate inputs and disable submit button for invalid data")
    void ownerFormValidationTest() {
        OwnersPage ownersPage = new OwnersPage(driver);
        ownersPage.open();
        ownersPage.clickAddOwner();

        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should be disabled initially");

        ownersPage.enterFirstName("12345");
        Assertions.assertTrue(ownersPage.isFirstNameInvalid(), "First Name field should be invalid (only letters allowed)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterFirstName("");
        Assertions.assertTrue(ownersPage.isFirstNameInvalid(), "First Name field should be invalid (can't be empty)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterLastName("12345");
        Assertions.assertTrue(ownersPage.isLastNameInvalid(), "Last Name field should be invalid (only letters allowed)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterLastName("");
        Assertions.assertTrue(ownersPage.isLastNameInvalid(), "Last Name field should be invalid (can't be empty)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterTelephone("NotANumber");
        Assertions.assertTrue(ownersPage.isTelephoneInvalid(), "Telephone field should be invalid (only digits allowed)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterTelephone("");
        Assertions.assertTrue(ownersPage.isTelephoneInvalid(), "Telephone field should be invalid (can't be empty)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterAddress("ValidAddress");
        Assertions.assertFalse(ownersPage.isAddressInvalid(), "Address field should be valid");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterAddress("");
        Assertions.assertTrue(ownersPage.isAddressInvalid(), "Address field should be invalid (can't be empty)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterCity("ValidCity");
        Assertions.assertFalse(ownersPage.isCityInvalid(), "City field should be valid");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.enterCity("");
        Assertions.assertTrue(ownersPage.isCityInvalid(), "City field should be invalid (can't be empty)");
        Assertions.assertFalse(ownersPage.isSubmitButtonEnabled(), "Submit button should remain disabled");

        ownersPage.fillOwnerForm("ValidName", "ValidLast", "ValidAddress", "ValidCity", "1234567890");
        Assertions.assertTrue(ownersPage.isSubmitButtonEnabled(), "Submit button should be enabled for valid form");
    }
}