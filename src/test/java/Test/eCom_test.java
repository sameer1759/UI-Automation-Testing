package Test;

import com.microsoft.playwright.*;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class eCom_test {
    Playwright playwright;
    Browser browser;
    Page page;
    @BeforeMethod
    public void setup()
    {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false));
        page = browser.newPage();
        page.navigate("https://shop.qaautomationlabs.com");
    }
    @Test
    public void ecomAutomation()
    {
       String loginInfo = page.locator(".qa-demo-box").innerText();
       System.out.println(loginInfo);
       loginInfo.split(" ");
    }
}
