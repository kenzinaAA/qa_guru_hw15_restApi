package homework;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetListUsersTests extends TestBase {
    @Test
    void getListUsersTest() {
        String
        supportUrl = "https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral",
        supportText = "Tired of writing endless social media content? Let Content Caddy generate it for you.";

        given()
                .header("x-api-key", apiKey)
                .log().uri()
                .when()
                    .queryParam("page", "7")
                    .get("/users")
                .then()
                    .log().status()
                    .log().body()
                    .statusCode(200)
                    .body("page", is(7))
                    .body("per_page", is(6))
                    .body("total", is(12))
                    .body("total_pages", is(2))
                    .body("data", is(empty()))
                    .body("support.url", is(supportUrl))
                    .body("support.text", is(supportText));
    }
}
