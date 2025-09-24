package Maven;

import org.junit.jupiter.api.Test;

class CheckoutTest extends BaseTest {

    @Test
    void testCheckout() {
        driver.get(baseUrl + "/profile");
        System.out.println("Running CheckoutTest on browser: " + System.getProperty("browser"));
    }
}