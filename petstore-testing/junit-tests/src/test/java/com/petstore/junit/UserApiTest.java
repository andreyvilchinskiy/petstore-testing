package com.petstore.junit;

import io.restassured.RestAssured;
import org.junit.jupiter.api.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserApiTest {

    @BeforeAll
    static void setup() { RestAssured.baseURI = "https://petstore.swagger.io/v2"; }

    @Test void loginUser() {
        given().queryParam("username", "user1").queryParam("password", "pass1")
        .when().get("/user/login")
        .then().statusCode(200);
    }

    @Test void getUserNotFound() {
        given().pathParam("username", "nonexistent999")
        .when().get("/user/{username}")
        .then().statusCode(404);
    }

    @Test void createUser() {
        String body = "{\"id\":10,\"username\":\"testuser\",\"firstName\":\"Test\",\"lastName\":\"User\",\"email\":\"test@test.com\",\"password\":\"pass\",\"phone\":\"123\",\"userStatus\":1}";
        given().contentType("application/json").body(body)
        .when().post("/user")
        .then().statusCode(200);
    }

    @Test void logoutUser() {
        given().when().get("/user/logout")
        .then().statusCode(200);
    }
}