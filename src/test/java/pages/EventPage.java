package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class EventPage {
    Page page;
    public EventPage(Page page)
    {
        this.page = page;
    }
    public void goTo()
    {
        page.getByTestId("nav-events").click();

    }
    public Locator waitForEventsToLoad()
    {
        Locator eventCard= page.getByTestId("event-card");
        assertThat(eventCard.first()).isVisible();
        return eventCard;
    }
    public Locator findEventCard(String titleCard)
    {
        Locator eventCard = waitForEventsToLoad();
        Locator targetedCard = eventCard.filter(new Locator.FilterOptions().setHasText(titleCard));
        assertThat(targetedCard).isVisible();
        return targetedCard;
    }
    public int getSeatsCount(String titleCard)
    {
//        assertThat(targetedCard).isVisible(new LocatorAssertions.IsVisibleOptions().setTimeout(1000)); // local assertion timeout
        Locator targetedCard = findEventCard(titleCard);
        String seatText = targetedCard.getByText("seats").innerText();
        System.out.println(seatText);
        return Integer.parseInt(seatText.split(" ")[0]);

    }
    public BookingFormPage proceedToBookingEvent(String titleCard)
    {
        Locator targetedCard = findEventCard(titleCard);
        targetedCard.getByText("Book Now").click();
        return new BookingFormPage(page);
    }

}
