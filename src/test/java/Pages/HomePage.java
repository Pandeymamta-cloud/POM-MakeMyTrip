package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

    WebDriver driver;

    @FindBy(xpath = "//span[text()='Flights']")
    WebElement flightsTab;

    @FindBy(xpath = "//span[text()='Trains']")
    WebElement trainsTab;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void goToFlights() {
        flightsTab.click();
    }

    public void goToTrains() {
        trainsTab.click();
    }
}