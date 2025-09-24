package Maven;

import org.junit.jupiter.api.Test;

class ProfileIT extends BaseTest {

    @Test
    void testProfileUpdate() {
        driver.get(baseUrl + "/profile");
        System.out.println("Running ProfileIT on browser: " + System.getProperty("browser"));
    }
}