package API;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasItem;

public class JsonPlaceholderAPITests {

    String baseUrl = "https://jsonplaceholder.typicode.com";

    @Test
    public void validateUsers() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", greaterThan(3))  // more than 3 users
                .body("name", hasItem("Ervin Howell")); // one user named "Ervin Howell"
    }
}