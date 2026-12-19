package Test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MockWebTest {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod(alwaysRun = true)
    public void setup()
    {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page = browser.newPage();
        page.navigate("https://eventhub.rahulshettyacademy.com/events");

    }
    @Test(groups = "smoke")
    public void MockTest()
    {
        page.getByLabel("Email").fill("sameerdukare07@gmail.com");
        page.getByLabel("Password").fill("Sameerbaby07@");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();
        assertThat(page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Browse Events →"))).isVisible();

        page.route("https://api.eventhub.rahulshettyacademy.com/api/events?page=1&limit=10", route -> route.fulfill(
                new Route.FulfillOptions().setPath(Paths.get("scr/test/resources/event.json"))
        ));
        page.navigate("https://eventhub.rahulshettyacademy.com/events");
        page.waitForTimeout(3000);
    }
}
