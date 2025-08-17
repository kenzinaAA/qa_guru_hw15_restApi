package homework;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.is;

public class CreateUserTests extends TestBase {

    @Test
    void successfulCreateUserTest() {
        String userData = "{\"email\": \"eve.holt@reqres.in\", \"password\": \"sinichka\"}";
        given()
                .header("x-api-key", apiKey)
                .body(userData)
                .contentType(JSON)
                .log().uri()
            .when()
                .post("/register")
            .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("id", is(4))
                .body("token", is("QpwL5tke4Pnpja7X4"));
    }

    @Test
    void unsuccessfulCreateUserTest() {
        String userData = "{\"email\": \"eve.holt@reqres.in\"}";
        given()
                .header("x-api-key", apiKey)
                .body(userData)
                .contentType(JSON)
                .log().uri()
                .when()
                    .post("/register")
                .then()
                    .log().status()
                    .log().body()
                    .statusCode(400)
                    .body("error", is("Missing password"));
    }
}