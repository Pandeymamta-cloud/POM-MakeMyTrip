package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    @FindBy(xpath = "//p[@data-cy='LoginHeaderText']")
    WebElement loginBtn;

    @FindBy(xpath = "//input[@class='font14 fullWidth']")
    WebElement mobile;

    @FindBy(xpath = "//button[@class='capText font16']")
    WebElement continueBtn;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void login(String number) {
        try {
            WebElement popup = driver.findElement(By.xpath("//textarea[@class='tp-dt-enhanced-input-box']"));
            if (popup.isDisplayed()) {
                popup.click();
            }
        } catch (Exception e) {
            // Popup not present, continue
        }

        loginBtn.click();
        mobile.sendKeys(number);
        continueBtn.click();
    }
}



