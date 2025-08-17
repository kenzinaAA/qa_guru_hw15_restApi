package homework;

import org.junit.jupiter.api.Test;

import java.security.Timestamp;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.*;

public class FailedUpdateUserTests extends TestBase{

    @Test
    void failedUpdateUserTest() {
        given()
                .header("x-api-key", apiKey)
                .body("{\"first_name\": \"Kate\"}")
                .contentType(JSON)
                .log().uri()
                .when()
                    .put("/users/2")
                .then()
                    .log().status()
                    .log().body()
                    .statusCode(200)
                    .body("first_name", is ("Kate"))
                    .body("updatedAt", is(notNullValue(Timestamp.class)));
    }
}
