package homework;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

public class FetchesUserTests extends TestBase {

    String
            supportUrl = "https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral",
            supportText = "Tired of writing endless social media content? Let Content Caddy generate it for you.";

    @Test
    void fetchesUserTest() {
        given()
                .header("x-api-key", apiKey)
                .log().uri()
                .get("/users/2")
                .then()
                    .log().status()
                    .log().body()
                    .statusCode(200)
                    .body("data.id", is(2))
                    .body("data.email", is("janet.weaver@reqres.in"))
                    .body("data.first_name", is ("Janet"))
                    .body("data.last_name", is("Weaver"))
                    .body("data.avatar", is("https://reqres.in/img/faces/2-image.jpg"))
                    .body("support.url", is(supportUrl))
                    .body("support.text", is(supportText));
    }
    @Test
    void failedFetchesUserTest() {
        given()
                .header("x-api-key", apiKey)
                .log().uri()
                .when()
                    .queryParam("page","3")
                    .get("/users")
                .then()
                    .log().status()
                    .log().body()
                    .statusCode(401)
                    .body("error", is("Missing API key"));
    }
}
