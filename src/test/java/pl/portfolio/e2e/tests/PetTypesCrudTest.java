package pl.portfolio.e2e.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.core.BaseCrudTest;
import pl.portfolio.e2e.pages.PetTypesPage;

@Feature("Pet Types CRUD")
public class PetTypesCrudTest extends BaseCrudTest {

    @Test
    @Description("Should add, edit and delete a pet type")
    void crudPetTypeTest() {
        PetTypesPage petTypesPage = new PetTypesPage(driver);
        petTypesPage.open();

        String typeName = "Dino";
        petTypesPage.addPetType(typeName);
        Assertions.assertTrue(petTypesPage.isPetTypePresent(typeName), "Pet Type should be added");

        String newTypeName = typeName + "_Rex";
        petTypesPage.editPetType(typeName, newTypeName);
        Assertions.assertTrue(petTypesPage.isPetTypePresent(newTypeName), "Pet Type should be updated");

        petTypesPage.deletePetType(newTypeName);
        Assertions.assertFalse(petTypesPage.isPetTypePresent(newTypeName), "Pet Type should be deleted");
    }
}