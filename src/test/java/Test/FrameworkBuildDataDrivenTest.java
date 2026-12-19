package Test;

import com.microsoft.playwright.Locator;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.*;
import utils.DataProviderUtil;

import java.io.IOException;
import java.util.HashMap;

public class FrameworkBuildDataDrivenTest extends TestBase{



        @DataProvider(name="eventBookingData")
        public Object[][]  eventBookingData() throws IOException {
            return DataProviderUtil.getJasonToMap("/src/test/eventBookingData.json");

        }
        @Test (dataProvider = "eventBookingData")//invoke browser

        public void test1(HashMap<String, String> data){
            LoginPage loginpage = new LoginPage(page,base_url);
            DashboardPage dashboardPage=loginpage.LoginToApplication();
            dashboardPage.waitForEventLoad();
            AdminEventspage adminEventspage= new AdminEventspage(page);
            adminEventspage.goTo();
            adminEventspage.createEvent(
                    data.get("titlePrefix"),
                    data.get("description"),
                    data.get("city"),
                    data.get("venue"),
                    data.get("dateTime"),
                    data.get("price"),
                    data.get("totalSeats")
            );


            //step 2 - finding that event

            EventPage eventpage = new EventPage(page);
            eventpage.goTo();
            eventpage.findEventCard(data.get("titlePrefix"));
            int seatNumBeforeBooking = eventpage.getSeatsCount(data.get("titlePrefix"));
            eventpage.proceedToBookingEvent(data.get("titlePrefix"));

            //Fill up form
            BookingFormPage bookingformpage = new BookingFormPage(page);
            bookingformpage.fillAndConfirm(
                    data.get("fullName"),
                    data.get("email"),
                    data.get("phone")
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


