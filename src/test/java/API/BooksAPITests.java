package API;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class BooksAPITests {
    String accessToken;

    @Test
    public void validateSimpleBooksAPI() {
        String baseUrl = "https://simple-books-api.glitch.me/status";

        given()
                .baseUri(baseUrl)
                .when()
                .get()
                .then()
                .statusCode(200)
                .body("status", equalTo("OK"));
    }

    @Test
    public void getAllBooks() {
        String baseUrl = "https://simple-books-api.click/books";

        JsonPath jsonPath =
                given()
                        .baseUri(baseUrl)
                        .when()
                        .get()
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath();

        List<String> titles = jsonPath.getList("name");
        List<String> types = jsonPath.getList("type");

        System.out.println("Books available:");
        for (String title : titles) {
            System.out.println(title);
            System.out.println(types);
        }
    }

    @Test
    public void validateAllTypesAreFiction() {
        String baseUrl = "https://simple-books-api.glitch.me/books";

        JsonPath jsonPath =
                given()
                        .baseUri(baseUrl)
                        .queryParams("type", "fiction")
                        .when()
                        .get()
                        .then()
                        .statusCode(200)
                        .extract()
                        .jsonPath();

        List<String> types = jsonPath.getList("type");

        System.out.println("Books available:");
        for (String type : types) {
            Assert.assertTrue(type.equals("fiction"));
        }
    }

    @Test
    public void getBookById() {
        int requestedId = 1; // Book ID to retrieve
        String baseUrl = "https://simple-books-api.glitch.me";

        JsonPath jsonPath =
                given()
                        .baseUri(baseUrl)
                        .contentType(ContentType.JSON)
                        .when()
                        .get("/books/" + requestedId)
                        .then()
                        .statusCode(200) // Step 2: Validate status code
                        .extract()
                        .jsonPath();

        int actualId = jsonPath.getInt("id");
        Assert.assertEquals(actualId, requestedId, "Book ID does not match!");

        String title = jsonPath.getString("name");
        String type = jsonPath.getString("type");
        boolean available = jsonPath.getBoolean("available");

        System.out.println("Book details:");
        System.out.println("ID: " + actualId);
        System.out.println("Title: " + title);
        System.out.println("Type: " + type);
        System.out.println("Available: " + available);
    }

    @Test
    public void generateAccessToken() {
        File jsonFile = new File("src/test/resources/payloads/ClientAPI.json");

        Response response =
                RestAssured.given()
                        .baseUri("https://simple-books-api.glitch.me")
                        .contentType(ContentType.JSON)
                        .body(jsonFile)
                        .when()
                        .post("/api-clients")
                        .then()
                        .statusCode(201)
                        .extract()
                        .response();

        // Extract token
        accessToken = response.jsonPath().getString("accessToken");
        System.out.println("Access Token: " + accessToken);
    }

    @Test
    public void placeOrder() {
        String baseUrl = "https://simple-books-api.glitch.me";

        String token = "4c0d7db719b2db38d761c9e3df7bfa8d4cfbc2afd2d9ac0d06568997d719521d";
        Assert.assertNotNull(token, "Access token is missing! Run GenerateAccessTokenTest first.");

        File jsonFile = new File("src/test/resources/payloads/BookOrder.json");

        // Step 1: Send POST request with Authorization header
        JsonPath jsonPath =
                given()
                        .baseUri(baseUrl)
                        .contentType(ContentType.JSON)
                        .header("Authorization", "Bearer " + token)
                        .body(jsonFile)
                        .when()
                        .post("/orders")
                        .then()
                        .statusCode(201) // Step 2: Validate status code
                        .extract()
                        .jsonPath();

        // Step 3: Extract order ID
        String orderId = jsonPath.getString("orderId");

        // Step 4: Validate orderId is returned
        Assert.assertNotNull(orderId, "Order ID is null!");
        Assert.assertTrue(orderId.length() > 0, "Order ID is empty!");

        // Step 5: Print order details
        System.out.println("Order placed successfully!");
        System.out.println("Order ID: " + orderId);
    }




}
