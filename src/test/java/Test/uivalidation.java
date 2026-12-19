package Test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class uivalidation {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod(alwaysRun = true)
    public void setup()
    {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page = browser.newPage();
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");

    }
    @Test(groups = "smoke")
    public void popupvalidation()
    {
        assertThat(page.getByPlaceholder("Hide/Show Example")).isVisible();
        page.locator("#hide-textbox").click();
        assertThat(page.getByPlaceholder("Hide/Show Example")).isHidden();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Alert")).click();
        page.onDialog(dialog -> dialog.accept());// can be written anywhere in the code

        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
//        page.waitForTimeout(3000);
//        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).click();
        FrameLocator framePage=page.frameLocator("#courses-iframe");
        framePage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();
        String tesxtCheck = framePage.locator(".inner-box h1").textContent();
        System.out.println(tesxtCheck);
    }
    @Test
    public void screenshot()
    {
//        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("pagess.png")));
        Locator hideBox = page.getByPlaceholder("Hide/Show Example");
        hideBox.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("hideboxss.png")));
    }
}
