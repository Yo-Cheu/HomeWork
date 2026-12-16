package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class DeleteTest {

    @Test
    public void deleteTest() {

        given()
                .contentType("application/json")
                .body("{\"name\":\"John\"}")

                .when()
                .delete("https://postman-echo.com/delete")

                .then()
                .statusCode(200)
                .body("json.name", equalTo("John"))
                .body("url", equalTo("https://postman-echo.com/delete"));
    }
}