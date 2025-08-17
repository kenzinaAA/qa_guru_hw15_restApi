package homework;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;

public class DeleteUserTests extends TestBase {

    @Test
    void deleteUserTest () {
        given()
                .header("x-api-key", apiKey)
                .contentType(JSON)
                .log().uri()
                .when()
                    .delete("/users/4")
                .then()
                    .log().status()
                    .log().body()
                    .statusCode(204);
    }
}
