package Maven;

import org.junit.jupiter.api.Test;

class LoginTest extends BaseTest {

    @Test
    void testLogin() {
        driver.get(baseUrl + "/profile");
        System.out.println("Running LoginTest on browser: " + System.getProperty("browser"));
    }
}