package tests;

import Pages.BookingPage;
import Pages.HomePage;
import Pages.TrainPage;
import org.testng.annotations.Test;

public class TrainBookingTest extends  BaseTest {
    @Test
    public void testTrainBooking() {

        HomePage home = new HomePage(driver);
        TrainPage train = new TrainPage(driver);
        BookingPage booking = new BookingPage(driver);

        home.goToTrains();
        train.searchTrain("Prayagraj", "Ghaziabad");
        train.selectTrain();

        booking.enterDetails();
        booking.proceed();
    }
}
