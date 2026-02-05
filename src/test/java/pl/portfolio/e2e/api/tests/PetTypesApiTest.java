package pl.portfolio.e2e.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.api.base.BaseApiTest;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.PetTypeDto;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("API Tests")
@Story("Pet Types Dictionary API")
public class PetTypesApiTest extends BaseApiTest {

    @Test
    @DisplayName("CREATE: Should create a new pet type")
    @Description("POST /pettypes - creates a dictionary value")
    void shouldCreatePetType() {
        PetTypeDto newType = PetTypeDto.builder().name("honey badger").build();

        PetTypeDto createdType = given()
                .body(newType)
                .when()
                .post(Routes.PET_TYPES)
                .then()
                .statusCode(201)
                .extract().as(PetTypeDto.class);

        assertThat(createdType.getId()).isNotNull();
        assertThat(createdType.getName()).isEqualTo("honey badger");
    }

    @Test
    @DisplayName("READ: Should get all pet types")
    void shouldGetAllPetTypes() {
        createPetTypeViaApi("mouse");

        PetTypeDto[] types = given()
                .when()
                .get(Routes.PET_TYPES)
                .then()
                .statusCode(200)
                .extract().as(PetTypeDto[].class);

        assertThat(types).extracting(PetTypeDto::getName)
                .contains("cat", "dog", "mouse");
    }

    @Test
    @DisplayName("UPDATE: Should update pet type")
    void shouldUpdatePetType() {
        PetTypeDto type = createPetTypeViaApi("snake");

        PetTypeDto updateData = PetTypeDto.builder()
                .id(type.getId())
                .name("python")
                .build();

        given()
                .body(updateData)
                .when()
                .put(Routes.TYPE_BY_ID, type.getId())
                .then()
                .statusCode(204);

        PetTypeDto updatedType = given()
                .when().get(Routes.TYPE_BY_ID, type.getId())
                .then().statusCode(200)
                .extract().as(PetTypeDto.class);

        assertThat(updatedType.getName()).isEqualTo("python");
    }

    @Test
    @DisplayName("DELETE: Should delete pet type")
    void shouldDeletePetType() {
        PetTypeDto type = createPetTypeViaApi("mouse deer");

        given()
                .when()
                .delete(Routes.TYPE_BY_ID, type.getId())
                .then()
                .statusCode(204);

        given()
                .when()
                .get(Routes.TYPE_BY_ID, type.getId())
                .then()
                .statusCode(404);
    }

    private PetTypeDto createPetTypeViaApi(String name) {
        PetTypeDto type = PetTypeDto.builder().name(name).build();
        return given()
                .body(type)
                .when().post(Routes.PET_TYPES)
                .then().statusCode(201)
                .extract().as(PetTypeDto.class);
    }
}