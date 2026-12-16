package lesson_8;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class GetTest {

    @Test
    public void getTest() {

        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")

                .when()
                .get("https://postman-echo.com/get")

                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"))
                .body("url", equalTo(
                        "https://postman-echo.com/get?foo1=bar1&foo2=bar2"
                ));
    }
}