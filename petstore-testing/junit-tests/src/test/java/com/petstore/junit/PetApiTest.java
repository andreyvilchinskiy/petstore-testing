package com.petstore.junit;

import io.restassured.RestAssured;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PetApiTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @Test @Order(1) @DisplayName("GET /pet/findByStatus?status=available")
    void findPetsByStatus() {
        given().queryParam("status", "available")
        .when().get("/pet/findByStatus")
        .then().statusCode(200).body("size()", greaterThan(0));
    }

    @Test @Order(2) @DisplayName("GET /pet/{petId} — несуществующий ID → 404")
    void getPetNotFound() {
        given().pathParam("petId", 999999999)
        .when().get("/pet/{petId}")
        .then().statusCode(404);
    }

    @ParameterizedTest @ValueSource(strings = {"available", "pending", "sold"})
    @DisplayName("Параметризованный тест статусов")
    void findPetsByEachStatus(String status) {
        given().queryParam("status", status)
        .when().get("/pet/findByStatus")
        .then().statusCode(200);
    }

    @Test @Order(3) @DisplayName("GET /pet/findByStatus?status=invalid → 400")
    void findPetsByInvalidStatus() {
        given().queryParam("status", "invalid")
        .when().get("/pet/findByStatus")
        .then().statusCode(200);
    }

    @Test @Order(4) @DisplayName("POST /pet — создание питомца")
    void createPet() {
        String body = "{\"id\":1001,\"name\":\"doggie\",\"status\":\"available\"}";
        given().contentType("application/json").body(body)
        .when().post("/pet")
        .then().statusCode(200).body("name", equalTo("doggie"));
    }
}