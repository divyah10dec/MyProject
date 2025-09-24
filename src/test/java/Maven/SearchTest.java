package Maven;


import org.junit.jupiter.api.Test;

class SearchTest extends BaseTest {

    @Test
    void testSearch() {
        driver.get(baseUrl + "/profile");
        System.out.println("Running SearchTest on browser: " + System.getProperty("browser"));
    }
}