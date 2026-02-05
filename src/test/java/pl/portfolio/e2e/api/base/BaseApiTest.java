package pl.portfolio.e2e.api.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.api.parallel.ResourceLock;
import pl.portfolio.e2e.common.utils.ApiResetClient;
import pl.portfolio.e2e.api.common.Routes;
import pl.portfolio.e2e.api.model.OwnerDto;
import pl.portfolio.e2e.api.model.PetDto;
import pl.portfolio.e2e.api.model.PetTypeDto;
import pl.portfolio.e2e.api.model.SpecialtyDto;
import pl.portfolio.e2e.common.config.TestConfig;

import java.util.Arrays;

import static io.restassured.RestAssured.given;

@Execution(ExecutionMode.SAME_THREAD)
@ResourceLock(value = "SYSTEM_DATABASE")
public class BaseApiTest {

    protected static RequestSpecification requestSpec;
    static final AllureRestAssured ALLURE_REST_ASSURED = new AllureRestAssured();

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = TestConfig.backendBaseUrl();

        requestSpec = new RequestSpecBuilder()
                .setBaseUri(TestConfig.backendBaseUrl())
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .addFilter(ALLURE_REST_ASSURED)
                .build();

        RestAssured.requestSpecification = requestSpec;
    }

    @BeforeEach
    void resetDatabase() {
        ApiResetClient.resetDatabase(RestAssured.baseURI);
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    protected OwnerDto createDefaultOwner() {
        OwnerDto owner = OwnerDto.builder()
                .firstName("Jan")
                .lastName("Kowalski")
                .address("Testowa 1")
                .city("Warszawa")
                .telephone("1234567890")
                .build();

        return given()
                .body(owner)
                .when().post(Routes.OWNERS)
                .then().statusCode(201)
                .extract().as(OwnerDto.class);
    }

    protected PetDto createDefaultPet(OwnerDto owner, String petName, String typeName) {
        PetTypeDto type = getPetTypeByName(typeName);

        PetDto pet = PetDto.builder()
                .name(petName)
                .birthDate("2023-01-01")
                .type(type)
                .ownerId(owner.getId())
                .build();

        return given()
                .body(pet)
                .when().post(Routes.OWNER_PETS, owner.getId())
                .then().statusCode(201)
                .extract().as(PetDto.class);
    }

    protected PetTypeDto getPetTypeByName(String typeName) {
        PetTypeDto[] types = given()
                .when().get(Routes.PET_TYPES)
                .then().statusCode(200)
                .extract().as(PetTypeDto[].class);

        return Arrays.stream(types)
                .filter(t -> t.getName().equals(typeName))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Pet Type not found: " + typeName));
    }

    protected SpecialtyDto getSpecialtyByName(String name) {
        SpecialtyDto[] specialties = given()
                .when().get(Routes.SPECIALTIES)
                .then().statusCode(200)
                .extract().as(SpecialtyDto[].class);

        return Arrays.stream(specialties)
                .filter(s -> s.getName().equals(name))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Specialty not found: " + name));
    }
}