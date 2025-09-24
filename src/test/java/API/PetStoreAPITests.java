package API;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class PetStoreAPITests {

    String baseUrl = "https://petstore.swagger.io/v2";

    @Test(priority = 1)
    public void createPetUsingFile() {
        File jsonFile = new File("src/test/resources/payloads/create-pet.json");

        given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .body(jsonFile)
                .when()
                .post("/pet")
                .then()
                .statusCode(200)
                .body("id", equalTo(12345))
                .body("name", equalTo("snoopie"))
                .body("status", equalTo("pending"));
    }

    @Test(priority = 2)
    public void validatePetDetails() {
        given()
                .baseUri(baseUrl)
                .when()
                .get("/pet/12345")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("category.name", equalTo("dog"))
                .body("name", equalTo("snoopie"))
                .body("status", equalTo("pending"));
    }
}