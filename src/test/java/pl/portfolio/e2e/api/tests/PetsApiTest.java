package pl.portfolio.e2e.api.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.api.base.BaseApiTest;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.OwnerDto;
import pl.portfolio.e2e.api.model.PetDto;
import pl.portfolio.e2e.api.model.PetTypeDto;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("API Tests")
@Story("Pets API CRUD")
public class PetsApiTest extends BaseApiTest {

    @Test
    @DisplayName("CREATE: Should create a new pet for existing owner")
    void shouldCreatePet() {
        OwnerDto owner = createDefaultOwner();
        PetTypeDto dogType = getPetTypeByName("dog");

        PetDto newPet = PetDto.builder()
                .name("Burek")
                .birthDate("2023-01-01")
                .type(dogType)
                .ownerId(owner.getId())
                .build();

        PetDto createdPet = given()
                .body(newPet)
                .when()
                .post(Routes.OWNER_PETS, owner.getId())
                .then()
                .statusCode(201)
                .extract().as(PetDto.class);

        assertThat(createdPet.getId()).isNotNull();
        assertThat(createdPet.getName()).isEqualTo("Burek");
        assertThat(createdPet.getOwnerId()).isEqualTo(owner.getId());
    }

    @Test
    @DisplayName("READ: Should get all pets")
    void shouldGetAllPets() {
        OwnerDto owner = createDefaultOwner();
        createDefaultPet(owner, "Mruczek", "cat");

        PetDto[] pets = given()
                .when()
                .get(Routes.PETS)
                .then()
                .statusCode(200)
                .extract().as(PetDto[].class);

        assertThat(pets).extracting(PetDto::getName)
                .contains("Mruczek");
    }

    @Test
    @DisplayName("UPDATE: Should update existing pet")
    void shouldUpdatePet() {
        OwnerDto owner = createDefaultOwner();
        PetDto existingPet = createDefaultPet(owner, "Reksio", "dog");

        PetDto updateData = PetDto.builder()
                .id(existingPet.getId())
                .name("Super Reksio")
                .birthDate(existingPet.getBirthDate())
                .type(existingPet.getType())
                .ownerId(owner.getId())
                .build();

        given()
                .body(updateData)
                .when()
                .put(Routes.PET_BY_ID, existingPet.getId())
                .then()
                .statusCode(204);

        PetDto updatedPet = given()
                .when().get(Routes.PET_BY_ID, existingPet.getId())
                .then().statusCode(200)
                .extract().as(PetDto.class);

        assertThat(updatedPet.getName()).isEqualTo("Super Reksio");
    }

    @Test
    @DisplayName("DELETE: Should delete pet")
    void shouldDeletePet() {
        OwnerDto owner = createDefaultOwner();
        PetDto existingPet = createDefaultPet(owner, "Chomik", "hamster");

        given()
                .when()
                .delete(Routes.PET_BY_ID, existingPet.getId())
                .then()
                .statusCode(204);

        given()
                .when()
                .get(Routes.PET_BY_ID, existingPet.getId())
                .then()
                .statusCode(404);
    }
}