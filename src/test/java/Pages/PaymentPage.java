package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage {

    WebDriver driver;

    @FindBy(xpath = "//div[contains(text(),'Credit Card')]")
    WebElement cardOption;

    @FindBy(xpath = "//button[contains(text(),'Pay')]")
    WebElement payBtn;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void makePayment() {
        cardOption.click();
        payBtn.click();
    }
}
