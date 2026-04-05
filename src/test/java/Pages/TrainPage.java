package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainPage {

    WebDriver driver;

    @FindBy(id = "fromCity")
    WebElement from;

    @FindBy(id = "toCity")
    WebElement to;

    @FindBy(xpath = "//a[text()='Search']")
    WebElement searchBtn;

    @FindBy(xpath = "(//button[text()='BOOK NOW'])[1]")
    WebElement bookTrain;

    public TrainPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void searchTrain(String fromCity, String toCity) {
        from.sendKeys(fromCity);
        to.sendKeys(toCity);
        searchBtn.click();
    }

    public void selectTrain() {
        bookTrain.click();
    }
}
