package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostRawTextTest {

    @Test
    public void postRawTextTest() {

        given()
                .contentType("text/plain")
                .body("This is raw text")

                .when()
                .post("https://postman-echo.com/post")

                .then()
                .statusCode(200)
                .body("data", equalTo("This is raw text"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }
}