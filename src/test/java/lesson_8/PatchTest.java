package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PatchTest {

    @Test
    public void patchTest() {

        given()
                .contentType("application/json")
                .body("{\"name\":\"John\", \"city\":\"Minsk\"}")

                .when()
                .patch("https://postman-echo.com/patch")

                .then()
                .statusCode(200)
                .body("json.name", equalTo("John"))
                .body("json.city", equalTo("Minsk"))
                .body("url", equalTo("https://postman-echo.com/patch"));
    }
}
