package tests;

import Pages.BookingPage;
import Pages.FlightPage;
import Pages.HomePage;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {
    @Test
    public void testFlightBooking() {

        HomePage home = new HomePage(driver);
        FlightPage flight = new FlightPage(driver);
        BookingPage booking = new BookingPage(driver);

        home.goToFlights();
        flight.searchFlight("Delhi", "Mumbai");
        flight.selectFlight();

        booking.enterDetails();
        booking.proceed();
    }
}
