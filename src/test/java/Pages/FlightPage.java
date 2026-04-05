package Pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class FlightPage {

    WebDriver driver;

    @FindBy(id = "fromCity")
    WebElement from;

    @FindBy(id = "toCity")
    WebElement to;

    @FindBy(xpath = "//a[@class='primaryBtn font24 latoBold widgetSearchBtn ']")
    WebElement searchBtn;

    @FindBy(xpath = "//button[@class='lato-black button buttonPrimary fontSize12 flexOne'][1]")
    WebElement bookNow;

    public FlightPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchFlight(String fromCity, String toCity) {
        from.sendKeys(fromCity);
        to.sendKeys(toCity);
        searchBtn.click();
    }

    public void selectFlight() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(bookNow));

        // If you need another wait, just reuse the same variable
        wait.until(ExpectedConditions.visibilityOf(bookNow));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", bookNow);
        bookNow.click();
    }
    }
