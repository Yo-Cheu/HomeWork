package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PutTest {

    @Test
    public void putTest() {

        given()
                .contentType("application/json")
                .body("{\"name\":\"John\", \"age\":25}")

                .when()
                .put("https://postman-echo.com/put")

                .then()
                .statusCode(200)
                .body("json.name", equalTo("John"))
                .body("json.age", equalTo(25))
                .body("url", equalTo("https://postman-echo.com/put"));
    }
}
