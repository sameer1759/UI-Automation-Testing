package Test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;

public class LoginPage {
    Playwright playwright;
    Browser browser;
    Page page;
    BrowserContext context;

    public LoginPage(Page page, String baseUrl) {

    }

    @BeforeMethod
    public void setup()
    {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        //chrome-incognito, normal
        context = browser.newContext();// context will create a new icognito tab
        // Start tracing before creating / navigating a page.
//        context.tracing().start(new Tracing.StartOptions()
//                .setScreenshots(true)
//                .setSnapshots(true)
//                .setSources(true));

        page= context.newPage();
        page.navigate("https://rahulshettyacademy.com/loginpagePractise/");

    }
    @Test
    public void ChildWindowHandling()
    {
        Locator blinkingText = page.locator(".blinkingText");
        Page childPage = context.waitForPage(()->blinkingText.first().click()); //new page
        childPage.waitForLoadState();

        // grab email from childPage
        //Please email us at mentor@rahulshettyacademy.com with below template to receive response
        String childText = childPage.locator(".red").textContent();
        String emailId= childText.split("at ")[1].split(" ")[0];
        System.out.println(emailId);

        //fill email in the form
        page.locator("#username").fill(emailId);
//        System.out.println(page.locator("#username").inputValue());


    }
    @Test
    public void uiControl()
    {
        Locator userRdBtn=  page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("User"));
        userRdBtn.click();

        page.waitForTimeout(1000);
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Okay")).click();
        Assert.assertTrue(userRdBtn.isChecked());
        Locator chkBox = page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName("I Agree to the terms and conditions"));
        chkBox.check();
        Assert.assertTrue(chkBox.isChecked());
        page.waitForTimeout(3000);


    }
    @AfterMethod
            public void teardown()
    {
//        // Stop tracing and export it into a zip archive.
//        context.tracing().stop(new Tracing.StopOptions()
//                .setPath(Paths.get("trace.zip")));
    }

    public DashboardPage LoginToApplication() {
        return null;
    }
}

