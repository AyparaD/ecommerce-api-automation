package api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import io.qameta.allure.testng.AllureTestNg;
import org.testng.annotations.Listeners;

@Listeners({AllureTestNg.class})
public class ProductApiTest {

    @Test
    public void getProductsTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .get("/products")

                .then()
                .statusCode(200)
                .body("products", not(empty()))
                .body("products[0].id", notNullValue())
                .body("products[0].title", notNullValue())
                .body("products[0].price", notNullValue());
    }


    @Test
    public void getNonExistingProductTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .get("/products/99999")

                .then()
                .statusCode(404);
    }


    @Test
    public void getSingleProductTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .get("/products/1")

                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", notNullValue())
                .body("price", greaterThan(0f));
    }


    @Test
    public void createProductTest() {

        given()
                .baseUri("https://dummyjson.com")
                .header("Content-Type", "application/json")
                .body("{"
                        + "\"title\":\"QA Automation Product\","
                        + "\"price\":1500"
                        + "}")

                .when()
                .post("/products/add")

                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo("QA Automation Product"))
                .body("price", equalTo(1500));
    }


    @Test
    public void updateProductTest() {

        given()
                .baseUri("https://dummyjson.com")
                .header("Content-Type", "application/json")
                .body("{"
                        + "\"title\":\"Updated QA Product\","
                        + "\"price\":2000"
                        + "}")

                .when()
                .put("/products/1")

                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("Updated QA Product"))
                .body("price", equalTo(2000));
    }


    @Test
    public void patchProductTest() {

        given()
                .baseUri("https://dummyjson.com")
                .header("Content-Type", "application/json")
                .body("{\"price\":2500}")

                .when()
                .patch("/products/1")

                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("price", equalTo(2500));
    }

    @Test
    public void deleteProductTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .delete("/products/1")

                .then()
                .statusCode(200)
                .body("isDeleted", equalTo(true));
    }

    @Test
    public void getInvalidProductIdTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .get("/products/abc")

                .then()
                .statusCode(404);
    }

    @Test
    public void getInvalidEndpointTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .get("/invalid-endpoint")

                .then()
                .statusCode(404);
    }

    @Test
    public void createProductWithEmptyBodyTest() {

        given()
                .baseUri("https://dummyjson.com")
                .header("Content-Type", "application/json")
                .body("{}")

                .when()
                .post("/products/add")

                .then()
                .statusCode(201);
    }


    @Test
    public void validLoginTest() {

        given()
                .baseUri("https://dummyjson.com")
                .contentType("application/json")
                .body("{"
                        + "\"username\":\"emilys\","
                        + "\"password\":\"emilyspass\""
                        + "}")

                .when()
                .post("/auth/login")

                .then()
                .statusCode(200)
                .body("accessToken", notNullValue())
                .body("username", equalTo("emilys"));
    }

    @Test
    public void invalidLoginTest() {

        given()
                .baseUri("https://dummyjson.com")
                .contentType("application/json")
                .body("{"
                        + "\"username\":\"emilys\","
                        + "\"password\":\"wrongpassword\""
                        + "}")

                .when()
                .post("/auth/login")

                .then()
                .statusCode(400);
    }

    @Test
    public void loginWithoutPasswordTest() {

        given()
                .baseUri("https://dummyjson.com")
                .contentType("application/json")
                .body("{\"username\":\"emilys\"}")

                .when()
                .post("/auth/login")

                .then()
                .statusCode(400);
    }

    @Test
    public void getUserWithValidTokenTest() {

        String token =
                given()
                        .baseUri("https://dummyjson.com")
                        .contentType("application/json")
                        .body("{"
                                + "\"username\":\"emilys\","
                                + "\"password\":\"emilyspass\""
                                + "}")

                        .when()
                        .post("/auth/login")

                        .then()
                        .statusCode(200)
                        .extract()
                        .path("accessToken");

        given()
                .baseUri("https://dummyjson.com")
                .header("Authorization", "Bearer " + token)

                .when()
                .get("/auth/me")

                .then()
                .statusCode(200)
                .body("username", equalTo("emilys"));
    }

    @Test
    public void getUserWithoutTokenTest() {

        given()
                .baseUri("https://dummyjson.com")

                .when()
                .get("/auth/me")

                .then()
                .statusCode(401);
    }

}

