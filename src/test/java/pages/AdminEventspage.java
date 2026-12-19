package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AdminEventspage {
    Page page;
    private static final String EVENT_TITLE = "#event-title-input";
    private static final String DESCRIPTION_AREA ="#admin-event-form textarea";
//    private static final String CATEGORY_LABEL = "Category";
    private static final String CITY_PLACEHOLDER ="e.g. Bangalore";
    private static final String VENUE_PLACEHOLDER ="Venue name & address";
    private static final String EVENT_DATE_TIME_LABEL = "Event Date & Time";
    private static final String PRICE_PALCEHOLDER ="0.00";
    private static final String SEATS_PLACEHOLDER = "e.g. 500";
    private static final String ADD_EVENT_BTN = "#admin-event-form button";
    private static final String SUCCESS_TOAST ="Event created!";


    public AdminEventspage(Page page)
    {
        this.page = page;
    }
    public void goTo()
    {
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →")).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add New Event")).click();
    }
    public void createEvent(String title, String discription, String city, String venue, String dateTime, String price, String seats )
    {
        page.locator(EVENT_TITLE).fill(title);
        page.locator(DESCRIPTION_AREA).fill(discription);
//        page.getByLabel(CATEGORY_LABEL).selectOption("Concert");
        page.getByPlaceholder(CITY_PLACEHOLDER).fill(city);
        page.getByPlaceholder(VENUE_PLACEHOLDER).fill(venue);
        page.getByLabel(EVENT_DATE_TIME_LABEL).fill(dateTime);
        page.getByPlaceholder(PRICE_PALCEHOLDER).fill(price);
        page.getByPlaceholder(SEATS_PLACEHOLDER).fill(seats );

        page.locator(ADD_EVENT_BTN).click();
        assertThat(page.getByText(SUCCESS_TOAST)).isVisible();
    }
}
