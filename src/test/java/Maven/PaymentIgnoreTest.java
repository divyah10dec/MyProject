package Maven;


import org.junit.jupiter.api.Test;

class PaymentIgnoreTest extends BaseTest {

    @Test
    void testPayment() {
        driver.get(baseUrl + "/profile");
        System.out.println("Running PaymentIgnoreTest on browser: " + System.getProperty("browser"));
    }
}
