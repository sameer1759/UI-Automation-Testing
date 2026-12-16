import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
public class FrameworkBuildTest extends TestBase{


        Playwright playwright;
        Browser browser;
        Page page;
        @BeforeMethod
        public void setup()
        {

            playwright = Playwright.create(); //Here Playwright is an Interface provided by Playeright
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            page= browser.newPage();

            PlaywrightAssertions.setDefaultAssertionTimeout(7000);
        }

        @Test //invoke browser
        public void test1(){
//        Playwright playwright = Playwright.create(); //Here Playwright is an Interface provided by Playeright
//        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));// browser is an object
//        // use this inside launch() to run it in head mode: new BrowserType.LaunchOptions().setHeadless(false)
//        // Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
//        //use the above line to run test in your local browser
//        Page page= browser.newPage();
//
//         page.navigate("https://eventhub.rahulshettyacademy.com/login");
            page.navigate(base_url);
            System.out.println(page.title());
            assertThat(page).hasTitle("EventHub — Discover & Book Events");
            // step 1 - Creating new event
            page.getByLabel("Email").fill("sameerdukare07@gmail.com");
//       page.getByPlaceholder("you@email.com").fill("sameer@gmail.com");   THIS CAN BE USED TO FILL STRINGS USING PLACEHOLDERS
            page.getByLabel("Password").fill("Sameerbaby07@");
            page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();
            assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →")).click();
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Event")).click();

            page.locator("#event-title-input").fill("BGMI Tournament");
            page.locator("#admin-event-form textarea").fill("Prizepool Of 5CR");
            page.getByLabel("Category").selectOption("Concert");
            page.getByPlaceholder("e.g. Bangalore").fill("Wardha");
            page.getByPlaceholder("Venue name & address").fill("Balaji Restauarant");
            page.getByLabel("Event Date & Time").fill("2026-11-25T09:36");
            page.getByPlaceholder("0.00").fill("99");
            page.getByPlaceholder("e.g. 500").fill("16");
            page.locator("#admin-event-form button").click();

            //step 2 - finding that event
//        PlaywrightAssertions.setDefaultAssertionTimeout(7000); //will set global assertion time to 7s
//        page.waitForTimeout(2000);
            assertThat(page.getByText("Event created!")).isVisible();
            page.getByTestId("nav-events").click();
            Locator eventCard= page.getByTestId("event-card");
            System.out.println(eventCard.count());
            Locator targetedCard = eventCard.filter(new Locator.FilterOptions().setHasText("BGMI Tournament"));
            assertThat(targetedCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1000)); // local assertion timeout
            String seatText = targetedCard.getByText("seats").innerText();
            System.out.println(seatText);
            int seatNumBeforeBooking = Integer.parseInt(seatText.split(" ")[0]);

            targetedCard.getByText("Book Now").click();

            //Fill up form
            page.getByPlaceholder("Your full name").fill("Sameer Dukare");
            page.getByLabel("Email").fill("sameerdukare07@gmail.com");
            page.locator("#phone").fill("8080981759");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Confirm Booking")).click();
            assertThat(page.getByText("Your tickets are reserved.")).isVisible();
            String bookings = page.locator(".booking-ref").innerText();
            System.out.println(bookings);
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("View My Bookings")).click();

            //Validating the bookings
            Locator bookingCards = page.locator("#booking-card");
            Locator targetedBookingCard= bookingCards.filter(new Locator.FilterOptions().setHasText(bookings));
            assertThat(targetedBookingCard).isVisible();

            //seats reduction check
            page.getByTestId("nav-events").click();
            Locator eventCardnew= page.getByTestId("event-card");

            Locator targetedCardnew = eventCard.filter(new Locator.FilterOptions().setHasText("BGMI Tournament"));
            assertThat(targetedCardnew).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1000)); // local assertion timeout
            String seatTextnew = targetedCardnew.getByText("seats").innerText();
            System.out.println(seatTextnew);

            //compairing the no of seats
            int seatNumAfterBooking = Integer.parseInt(seatTextnew.split(" ")[0]);
            Assert.assertTrue(seatNumAfterBooking < seatNumBeforeBooking);
        }
        @AfterMethod
        public void tearDown() {
            browser.close();
            playwright.close();
        }

    }


