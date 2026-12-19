package Test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Ui_Automation {
    Playwright playwright;
    Browser browser;
    Page page;
    @BeforeMethod(alwaysRun = true)
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setSlowMo(500));
        page = browser.newPage();
        page.navigate("https://rahulshettyacademy.com/AutomationPractice/");
    }
    @Test
    public void test1()
    {
        //RADIO BUTTON
        page.locator("input[value$='radio2']").check();
        Assert.assertTrue(page.locator("input[value$='radio2']").isChecked());

        //SUGGESTION DROPDOWN
        page.locator("#autocomplete").fill("ind");
        page.getByText("India", new Page.GetByTextOptions().setExact(true)).click();

        //DROPODOWN
        page.locator("#dropdown-class-example").selectOption("option2");

        //CHECKBOX
        page.locator("#checkBoxOption1").check();
        Assert.assertTrue(page.locator("#checkBoxOption1").isChecked());

        //OPEN NEW TAB
//        page.locator("#opentab").click();


        //ALERT
        page.locator("#name").fill("UI Automation");
        page.locator("#confirmbtn").click();
        page.onDialog(dialog -> dialog.accept());// To accept the alert

        //HIDE/SHOW TEXTBOX
        page.locator("#displayed-text").fill("UI Automation");
        page.locator("#show-textbox").click();
        page.locator("#hide-textbox").click();
        page.locator("#show-textbox").click();
        page.locator("#hide-textbox").click();


        //MOUSE HOVER
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Mouse Hover")).hover();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Top")).click();

        //IFRAME
        FrameLocator framePage = page.frameLocator("#courses-iframe");
        framePage.getByRole(AriaRole.LINK, new FrameLocator.GetByRoleOptions().setName("Learning paths")).click();

        page.waitForTimeout(3000);




    }
}
