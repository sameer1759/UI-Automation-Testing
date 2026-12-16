package Test;

import com.microsoft.playwright.Locator;
import org.testng.annotations.Test;
import pages.*;

public class FrameworkBuildDataDrivenTest extends TestBase{




        @Test //invoke browser
        public void test1(){
            String eventTitle = "BGMI SCRIMS";
            LoginPage loginpage = new LoginPage(page,base_url);
            DashboardPage dashboardPage=loginpage.LoginToApplication();
            dashboardPage.waitForEventLoad();
            AdminEventspage adminEventspage= new AdminEventspage(page);
            adminEventspage.goTo();
            adminEventspage.createEvent(
                    eventTitle,
                    "5CR- PRIZEPOOL",
                    "WARDHA",
                    "CIRCUS GROUND",
                    "2027-12-31T10:00",
                    "100",
                    "500"
            );


            //step 2 - finding that event

            EventPage eventpage = new EventPage(page);
            eventpage.goTo();
            eventpage.findEventCard(eventTitle);
            int seatNumBeforeBooking = eventpage.getSeatsCount(eventTitle);
            eventpage.proceedToBookingEvent(eventTitle);

            //Fill up form
            BookingFormPage bookingformpage = new BookingFormPage(page);
            bookingformpage.fillAndConfirm(
                    "Sameer Dukare",
                    "sameerdukare07@gmail.com",
                    "8080981759"
            );

            //Validating the bookings
//            Locator bookingCards = page.locator("#booking-card");
//            Locator targetedBookingCard= bookingCards.filter(new Locator.FilterOptions().setHasText(bookings));
//            assertThat(targetedBookingCard).isVisible();

            //seats reduction check
            page.getByTestId("nav-events").click();
            Locator eventCardnew= page.getByTestId("event-card");


        }


    }


