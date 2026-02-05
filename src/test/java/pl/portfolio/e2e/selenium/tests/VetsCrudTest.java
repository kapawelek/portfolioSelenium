package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseCrudTest;
import pl.portfolio.e2e.selenium.pages.VetsPage;

@Feature("Vets CRUD")
public class VetsCrudTest extends BaseCrudTest {

    @Test
    @Description("Should add and edit a vet")
    void addAndEditVetTest() {
        VetsPage vetsPage = new VetsPage(driver);
        vetsPage.open();

        String lastName = "Dolittle";
        vetsPage.addVet("John", lastName);
        Assertions.assertTrue(vetsPage.isVetPresent("John " + lastName), "Vet should be added");

        String newFirstName = "Doctor";
        vetsPage.editVet("John " + lastName, newFirstName);

        Assertions.assertTrue(vetsPage.isVetPresent(newFirstName + " " + lastName), "Vet name should be updated");
    }
}