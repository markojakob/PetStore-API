package tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetTests extends tests.BaseTest {

    int petId = 12345;
    @Test(priority = 1)
    public void shouldCreatePet_WhenValidDataProvided() {

        String body = "{\n" +
                "  \"id\": " + petId + ",\n" +
                "  \"name\": \"Dog\",\n" +
                "  \"status\": \"available\"\n" +
                "}";

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo("Dog"));
    }

    @Test(priority = 2)
    public void shouldGetPetById_WhenPetExists() {

        given()
                .when()
                .get("/pet/" + petId)
                .then()
                .statusCode(200)
                .body("id", equalTo(petId));
    }

    @Test(priority = 3)
    public void shouldDeletePet_WhenValidIdIsGiven() {

        given()
                .when()
                .delete("/pet/" + petId)
                .then()
                .statusCode(200);
    }
    @Test(priority = 4)
    public void shouldReturn404_WhenPetIdDoesNotExist() {
        given()
                .when()
                .get("/pet/" + 0)
                .then()
                .statusCode(404);
    }
    @Test(priority = 5)
    public void shouldCreatePet_WhenNameIsEmpty() {
        String body = "{ \"id\": 12346, \"name\": \"\", \"status\": \"available\" }";
        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("name", equalTo(""));
    }
}