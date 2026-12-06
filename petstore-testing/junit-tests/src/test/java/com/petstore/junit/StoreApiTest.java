package com.petstore.junit;

import io.restassured.RestAssured;
import org.junit.jupiter.api.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class StoreApiTest {

    @BeforeAll
    static void setup() { RestAssured.baseURI = "https://petstore.swagger.io/v2"; }

    @Test void getInventory() {
        given().when().get("/store/inventory")
        .then().statusCode(200).body("$", notNullValue());
    }

    @Test void getOrderNotFound() {
        given().pathParam("orderId", 999999)
        .when().get("/store/order/{orderId}")
        .then().statusCode(404);
    }

    @Test void placeOrder() {
        String body = "{\"id\":1,\"petId\":1,\"quantity\":2,\"status\":\"placed\"}";
        given().contentType("application/json").body(body)
        .when().post("/store/order")
        .then().statusCode(200).body("status", equalTo("placed"));
    }

    @Test void deleteOrder() {
        given().pathParam("orderId", 1)
        .when().delete("/store/order/{orderId}")
        .then().statusCode(anyOf(is(200), is(404)));
    }
}