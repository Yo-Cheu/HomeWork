package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostFormDataTest {

    @Test
    public void postFormDataTest() {

        given()
                .contentType("application/x-www-form-urlencoded;charset=UTF-8")
                .formParam("name", "John")

                .when()
                .post("https://postman-echo.com/post")

                .then()
                .statusCode(200)
                .body("data", equalTo(""))
                .body("form.name", equalTo("John"))
                .body("url", equalTo("https://postman-echo.com/post"));
    }
}