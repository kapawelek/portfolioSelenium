package pl.portfolio.e2e.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.api.base.BaseApiTest;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.SpecialtyDto;
import pl.portfolio.e2e.api.model.VetDto;

import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("API Tests")
@Story("Vets API CRUD")
public class VetsApiTest extends BaseApiTest {

    @Test
    @DisplayName("CREATE: Should create a new vet with specialty")
    @Description("POST /vets - creates vet linked to a specialty")
    void shouldCreateNewVet() {
        SpecialtyDto radiology = getSpecialtyByName("radiology");
        VetDto newVet = prepareVetDto(radiology);

        VetDto createdVet = given()
                .body(newVet)
                .when()
                .post(Routes.VETS)
                .then()
                .statusCode(201)
                .extract().as(VetDto.class);

        assertThat(createdVet.getId()).isNotNull();
        assertThat(createdVet.getLastName()).isEqualTo("Dolittle");

        assertThat(createdVet.getSpecialties())
                .isNotEmpty()
                .extracting(SpecialtyDto::getName)
                .contains("radiology");
    }

    @Test
    @DisplayName("READ: Should get all vets")
    @Description("GET /vets - returns list")
    void shouldGetAllVets() {
        createVetViaApi(prepareVetDto(null));

        VetDto[] vets = given()
                .when()
                .get(Routes.VETS)
                .then()
                .statusCode(200)
                .extract().as(VetDto[].class);

        assertThat(vets).isNotEmpty();
        assertThat(vets).extracting(VetDto::getLastName)
                .contains("Dolittle");
    }

    @Test
    @DisplayName("UPDATE: Should update existing vet")
    @Description("PUT /vets/{id} - updates resource")
    void shouldUpdateVet() {
        VetDto existingVet = createVetViaApi(prepareVetDto(null));
        Integer vetId = existingVet.getId();

        VetDto updateData = VetDto.builder()
                .id(vetId)
                .firstName("Doctor")
                .lastName(existingVet.getLastName())
                .specialties(existingVet.getSpecialties())
                .build();

        given()
                .body(updateData)
                .when()
                .put(Routes.VET_BY_ID, vetId)
                .then()
                .statusCode(204);

        VetDto updatedVet = given()
                .when()
                .get(Routes.VET_BY_ID, vetId)
                .then()
                .statusCode(200)
                .extract().as(VetDto.class);

        assertThat(updatedVet.getFirstName()).isEqualTo("Doctor");
    }

    @Test
    @DisplayName("DELETE: Should delete vet")
    @Description("DELETE /vets/{id} - removes resource")
    void shouldDeleteVet() {
        VetDto existingVet = createVetViaApi(prepareVetDto(null));
        Integer vetId = existingVet.getId();

        given()
                .when()
                .delete(Routes.VET_BY_ID, vetId)
                .then()
                .statusCode(204);

        given()
                .when()
                .get(Routes.VET_BY_ID, vetId)
                .then()
                .statusCode(404);
    }

    private VetDto prepareVetDto(SpecialtyDto specialty) {
        List<SpecialtyDto> specialties = (specialty != null)
                ? Collections.singletonList(specialty)
                : Collections.emptyList();

        return VetDto.builder()
                .firstName("John")
                .lastName("Dolittle")
                .specialties(specialties)
                .build();
    }

    private VetDto createVetViaApi(VetDto vetDto) {
        return given()
                .body(vetDto)
                .when()
                .post(Routes.VETS)
                .then()
                .statusCode(201)
                .extract().as(VetDto.class);
    }

}