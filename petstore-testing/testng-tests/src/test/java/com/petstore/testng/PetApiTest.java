package com.petstore.testng;

import io.restassured.RestAssured;
import org.testng.annotations.*;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PetApiTest {

    @BeforeClass
    public void setup() { RestAssured.baseURI = "https://petstore.swagger.io/v2"; }

    @Test(groups = "smoke", priority = 1)
    public void findPetsByStatus() {
        given().queryParam("status", "available")
        .when().get("/pet/findByStatus")
        .then().statusCode(200).body("size()", greaterThan(0));
    }

    @Test(groups = "regression", dependsOnMethods = "findPetsByStatus")
    public void verifyFirstPetHasId() {
        given().queryParam("status", "available")
        .when().get("/pet/findByStatus")
        .then().body("[0].id", notNullValue());
    }

    @DataProvider(name = "statuses")
    public Object[][] statusData() {
        return new Object[][] {{"available"}, {"pending"}, {"sold"}};
    }

    @Test(dataProvider = "statuses", groups = "regression")
    public void findPetsByEachStatus(String status) {
        given().queryParam("status", status)
        .when().get("/pet/findByStatus")
        .then().statusCode(200);
    }

    @Test(groups = "regression")
    public void findPetsByInvalidStatus() {
        given().queryParam("status", "invalid")
        .when().get("/pet/findByStatus")
        .then().statusCode(200);
    }

    @Test(groups = "smoke")
    public void createPet() {
        String body = "{\"id\":1001,\"name\":\"doggie\",\"status\":\"available\"}";
        given().contentType("application/json").body(body)
        .when().post("/pet")
        .then().statusCode(200).body("name", equalTo("doggie"));
    }

    @Test(groups = "regression")
    public void getPetNotFound() {
        given().pathParam("petId", 999999999)
        .when().get("/pet/{petId}")
        .then().statusCode(404);
    }
}