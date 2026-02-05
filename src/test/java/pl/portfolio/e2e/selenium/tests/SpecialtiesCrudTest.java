package pl.portfolio.e2e.selenium.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.selenium.core.BaseCrudTest;
import pl.portfolio.e2e.selenium.pages.SpecialtiesPage;

@Feature("Specialties CRUD")
public class SpecialtiesCrudTest extends BaseCrudTest {

    @Test
    @Description("Should add, edit and delete a specialty")
    void crudSpecialtyTest() {
        SpecialtiesPage specialtiesPage = new SpecialtiesPage(driver);
        specialtiesPage.open();

        String specialtyName = "neurology";
        specialtiesPage.addSpecialty(specialtyName);
        Assertions.assertTrue(specialtiesPage.isSpecialtyPresent(specialtyName), "Specialty should be added");

        String newSpecialtyName = specialtyName + "_edited";
        specialtiesPage.editSpecialty(specialtyName, newSpecialtyName);
        Assertions.assertTrue(specialtiesPage.isSpecialtyPresent(newSpecialtyName), "Specialty should be updated");

        specialtiesPage.deleteSpecialty(newSpecialtyName);
        Assertions.assertFalse(specialtiesPage.isSpecialtyPresent(newSpecialtyName), "Specialty should be deleted");
    }
}