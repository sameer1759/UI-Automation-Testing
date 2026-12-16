import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class TestBase {
    Playwright playwright;
    Browser browser;
    Page page;
    String base_url;

    @BeforeMethod
    public void setup() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
        prop.load(fis);
        String browserName = prop.getProperty("browser");
        if ("firefox".equals(browserName)){
            browser = playwright.firefox().launch();
        }
        else if ("safari".equals(browserName)) {
            browser = playwright.webkit().launch();
        }
        else {
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        };

        playwright = Playwright.create(); //Here Playwright is an Interface provided by Playeright
        page = browser.newPage();
        base_url = prop.getProperty("qa.base_url");
//        page.navigate(base_url);
        page.setDefaultTimeout(5000);

    }
}
