package tests;

import models.lombok.UpdateUserBodyLombokModel;
import models.lombok.UpdateUserResponseLombokModel;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;

import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static specs.RequestSpec.*;
import static specs.ResponseSpec.responseSpec;

public class UpdateUserTests extends TestBase{

    @Test
    void updateUserTest() {
        UpdateUserBodyLombokModel updateUser = new UpdateUserBodyLombokModel();
        updateUser.setName("Kate");

        UpdateUserResponseLombokModel response = step("Request", () ->
                given(requestSpec)
                .body(updateUser)
                .when()
                    .put("/users/2")
                .then()
                    .spec(responseSpec(200))
                        .extract()
                        .as(UpdateUserResponseLombokModel.class));

        step("Check response", () -> {
            assertEquals(updateUser.getName(), response.getName());
            assertEquals(LocalDate.now(ZoneOffset.UTC), Instant.parse(response.getUpdatedAt()).atZone(ZoneOffset.UTC).toLocalDate());
        });
    }
}
