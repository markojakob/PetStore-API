package tests;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class StoreTests extends BaseTest {

    int petId = 12345;
    @Test
    public void shouldCreateOrderWhenGivenValidData() {

        String body = "{\n" +
                "  \"id\": 101,\n" +
                "  \"petId\": " + petId + ",\n" +
                "  \"quantity\": 1,\n" +
                "  \"shipDate\": \"2026-04-05T10:00:00.000Z\",\n" +
                "  \"status\": \"placed\",\n" +
                "  \"complete\": true\n" +
                "}";

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/store/order")
                .then()
                .statusCode(200)
                .body("status", equalTo("placed"));
    }

    @Test
    public void shouldGetOrderById_WhenValidIdIsGiven() {
        int orderId = 101;

        given()
                .pathParam("orderId", orderId)
                .when()
                .get("/store/order/{orderId}")
                .then()
                .statusCode(200)
                .body("id", equalTo(orderId));
    }

    @Test
    public void shouldReturn404_WhenOrderDoesNotExist() {

        given()
                .pathParam("orderId", 99999999)
                .when()
                .get("/store/order/{orderId}")
                .then()
                .statusCode(404);
    }

    @Test
    public void shouldHandleNegativeQuantity() {

        String body = "{\n" +
                "  \"id\": 104,\n" +
                "  \"petId\": 12345,\n" +
                "  \"quantity\": -1,\n" +
                "  \"status\": \"placed\",\n" +
                "  \"complete\": true\n" +
                "}";

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/store/order")
                .then()
                .statusCode(200);
    }


}