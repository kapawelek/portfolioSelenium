package pl.portfolio.e2e.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.api.base.BaseApiTest;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.SpecialtyDto;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("API Tests")
@Story("Dictionaries - Specialties")
public class SpecialtiesApiTest extends BaseApiTest {

    @Test
    @DisplayName("CRUD: Should manage Specialties dictionary")
    @Description("Full CRUD cycle for Specialties: Create, Read, Update, Delete")
    void shouldManageSpecialties() {
        SpecialtyDto newSpecialty = SpecialtyDto.builder().name("dentist").build();

        SpecialtyDto createdSpecialty = given()
                .body(newSpecialty)
                .when()
                .post(Routes.SPECIALTIES)
                .then()
                .statusCode(201)
                .extract().as(SpecialtyDto.class);

        assertThat(createdSpecialty.getId()).isNotNull();
        assertThat(createdSpecialty.getName()).isEqualTo("dentist");

        SpecialtyDto[] allSpecialties = given()
                .when()
                .get(Routes.SPECIALTIES)
                .then()
                .statusCode(200)
                .extract().as(SpecialtyDto[].class);

        assertThat(allSpecialties).extracting(SpecialtyDto::getName)
                .contains("dentist");

        SpecialtyDto updateData = SpecialtyDto.builder()
                .id(createdSpecialty.getId())
                .name("surgery-dentist")
                .build();

        given()
                .body(updateData)
                .when()
                .put(Routes.SPECIALTY_BY_ID, createdSpecialty.getId())
                .then()
                .statusCode(204);

        SpecialtyDto updatedSpecialty = given()
                .when().get(Routes.SPECIALTY_BY_ID, createdSpecialty.getId())
                .then().statusCode(200)
                .extract().as(SpecialtyDto.class);

        assertThat(updatedSpecialty.getName()).isEqualTo("surgery-dentist");

        given()
                .when()
                .delete(Routes.SPECIALTY_BY_ID, createdSpecialty.getId())
                .then()
                .statusCode(204);

        given()
                .when()
                .get(Routes.SPECIALTY_BY_ID, createdSpecialty.getId())
                .then()
                .statusCode(404);
    }
}