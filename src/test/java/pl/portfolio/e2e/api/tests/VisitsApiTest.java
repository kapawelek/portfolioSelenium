package pl.portfolio.e2e.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.api.base.BaseApiTest;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.OwnerDto;
import pl.portfolio.e2e.api.model.PetDto;
import pl.portfolio.e2e.api.model.VisitDto;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("API Tests")
@Story("Visits API")
public class VisitsApiTest extends BaseApiTest {

    @Test
    @DisplayName("CREATE: Should create a new visit for a pet")
    @Description("POST /owners/{ownerId}/pets/{petId}/visits")
    void shouldCreateVisit() {
        OwnerDto owner = createDefaultOwner();
        PetDto pet = createDefaultPet(owner, "Zdrowy kitek", "cat");

        VisitDto newVisit = VisitDto.builder()
                .date("2024-01-01")
                .description("Przycinanie pazurów")
                .petId(pet.getId())
                .build();

        VisitDto createdVisit = given()
                .body(newVisit)
                .when()
                .post(Routes.OWNER_PET_VISITS, owner.getId(), pet.getId())
                .then()
                .statusCode(201)
                .extract().as(VisitDto.class);

        assertThat(createdVisit.getId()).isNotNull();
        assertThat(createdVisit.getDescription()).isEqualTo("Przycinanie pazurów");
        assertThat(createdVisit.getPetId()).isEqualTo(pet.getId());
    }

    @Test
    @DisplayName("READ: Should get all visits")
    @Description("GET /visits - verifies if the newly created visit is on the list")
    void shouldGetAllVisits() {
        OwnerDto owner = createDefaultOwner();
        PetDto pet = createDefaultPet(owner, "Chory pies", "dog");
        createVisitViaApi(owner, pet, "Operacja");

        VisitDto[] visits = given()
                .when()
                .get(Routes.VISITS)
                .then()
                .statusCode(200)
                .extract().as(VisitDto[].class);

        assertThat(visits).extracting(VisitDto::getDescription)
                .contains("Operacja");
    }

    private VisitDto createVisitViaApi(OwnerDto owner, PetDto pet, String description) {
        VisitDto visit = VisitDto.builder()
                .date("2024-02-02")
                .description(description)
                .petId(pet.getId())
                .build();

        return given()
                .body(visit)
                .when().post(Routes.OWNER_PET_VISITS, owner.getId(), pet.getId())
                .then().statusCode(201)
                .extract().as(VisitDto.class);
    }

}