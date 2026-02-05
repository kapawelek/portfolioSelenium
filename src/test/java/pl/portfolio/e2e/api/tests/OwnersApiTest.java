package pl.portfolio.e2e.api.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.portfolio.e2e.api.base.BaseApiTest;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.OwnerDto;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

@Feature("API Tests")
@Story("Owners API CRUD")
public class OwnersApiTest extends BaseApiTest {

    @Test
    @DisplayName("CREATE: Should create a new owner")
    @Description("POST /owners - creates resource and returns 201")
    void shouldCreateNewOwner() {
        OwnerDto newOwner = prepareOwnerDto();

        OwnerDto createdOwner = given()
                .body(newOwner)
                .when()
                .post(Routes.OWNERS)
                .then()
                .statusCode(201)
                .extract().as(OwnerDto.class);

        assertThat(createdOwner.getId()).isNotNull();
        assertThat(createdOwner.getFirstName()).isEqualTo(newOwner.getFirstName());
    }

    @Test
    @DisplayName("READ: Should get all owners")
    @Description("GET /owners - returns list of owners")
    void shouldGetAllOwners() {
        createOwnerViaApi(prepareOwnerDto());

        OwnerDto[] owners = given()
                .when()
                .get(Routes.OWNERS)
                .then()
                .statusCode(200)
                .extract().as(OwnerDto[].class);

        assertThat(owners).isNotEmpty();
        assertThat(owners).extracting(OwnerDto::getFirstName)
                .contains("Jan");
    }

    @Test
    @DisplayName("UPDATE: Should update existing owner")
    @Description("PUT /owners/{id} - updates resource")
    void shouldUpdateOwner() {
        OwnerDto existingOwner = createOwnerViaApi(prepareOwnerDto());
        Integer ownerId = existingOwner.getId();

        OwnerDto updateData = OwnerDto.builder()
                .id(ownerId)
                .firstName(existingOwner.getFirstName())
                .lastName(existingOwner.getLastName())
                .address("Nowy Adres 55")
                .city("Gdańsk")
                .telephone(existingOwner.getTelephone())
                .build();

        given()
                .body(updateData)
                .when()
                .put(Routes.OWNER_BY_ID, ownerId)
                .then()
                .statusCode(204);

        OwnerDto updatedOwner = given()
                .when()
                .get(Routes.OWNER_BY_ID, ownerId)
                .then()
                .statusCode(200)
                .extract().as(OwnerDto.class);

        assertThat(updatedOwner.getCity()).isEqualTo("Gdańsk");
        assertThat(updatedOwner.getAddress()).isEqualTo("Nowy Adres 55");
    }

    @Test
    @DisplayName("DELETE: Should delete owner")
    @Description("DELETE /owners/{id} - removes resource")
    void shouldDeleteOwner() {
        OwnerDto existingOwner = createOwnerViaApi(prepareOwnerDto());
        Integer ownerId = existingOwner.getId();

        given()
                .when()
                .delete(Routes.OWNER_BY_ID, ownerId)
                .then()
                .statusCode(204);

        given()
                .when()
                .get(Routes.OWNER_BY_ID, ownerId)
                .then()
                .statusCode(404);
    }

    private OwnerDto prepareOwnerDto() {
        return OwnerDto.builder()
                .firstName("Jan")
                .lastName("Testowy")
                .address("Ulica 1")
                .city("Warszawa")
                .telephone("1234567890")
                .build();
    }

    private OwnerDto createOwnerViaApi(OwnerDto ownerDto) {
        return given()
                .body(ownerDto)
                .when()
                .post(Routes.OWNERS)
                .then()
                .statusCode(201)
                .extract().as(OwnerDto.class);
    }
}