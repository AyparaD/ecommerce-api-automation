package api;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;



public class ProductApiTest extends BaseTest{

    @Test
    public void getProductsTest() {

        given()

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

                .when()
                .get("/products/99999")

                .then()
                .statusCode(404);
    }


    @Test
    public void getSingleProductTest() {

        given()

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

                .when()
                .delete("/products/1")

                .then()
                .statusCode(200)
                .body("isDeleted", equalTo(true));
    }

    @Test
    public void getInvalidProductIdTest() {

        given()

                .when()
                .get("/products/abc")

                .then()
                .statusCode(404);
    }

    @Test
    public void getInvalidEndpointTest() {

        given()

                .when()
                .get("/invalid-endpoint")

                .then()
                .statusCode(404);
    }

    @Test
    public void createProductWithEmptyBodyTest() {

        given()
                .header("Content-Type", "application/json")
                .body("{}")

                .when()
                .post("/products/add")

                .then()
                .statusCode(201);
    }
}

