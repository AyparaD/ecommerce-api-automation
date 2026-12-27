package api;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class AuthApiTest extends BaseTest {

    @Test
    public void validLoginTest() {

        given()
                .contentType("application/json")
                .body("{\"username\":\"" + TestData.USERNAME +
                        "\",\"password\":\"" + TestData.PASSWORD + "\"}")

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
                .contentType("application/json")
                .body("{\"username\":\"" + TestData.USERNAME +
                        "\",\"password\":\"wrongpassword\"}")
                .when()
                .post("/auth/login")
                .then()
                .statusCode(400);
    }

    @Test
    public void loginWithoutPasswordTest() {

        given()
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
                        .contentType("application/json")
                        .body("{\"username\":\"emilys\",\"password\":\"emilyspass\"}")

                        .when()
                        .post("/auth/login")

                        .then()
                        .statusCode(200)
                        .extract()
                        .path("accessToken");

        given()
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

                .when()
                .get("/auth/me")

                .then()
                .statusCode(401);
    }
}
