package tests;

import Pages.PaymentPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TransactionTest extends  BaseTest {
    @Test
public void testPaymentFlow() {

    PaymentPage payment = new PaymentPage(driver);
    payment.makePayment();

    Assert.assertTrue(driver.getCurrentUrl().contains("payment"));
}
}
