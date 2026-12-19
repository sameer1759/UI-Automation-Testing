package Test;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class TestBase {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    protected String base_url;

    @BeforeMethod
    public void initBrowser() throws IOException {
        Properties prop = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            prop.load(fis);
        }

        playwright = Playwright.create();   // pehle create

        String browserName = prop.getProperty("browser");
        BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(false);

        if ("firefox".equals(browserName)) {
            browser = playwright.firefox().launch(options);
        } else if ("safari".equals(browserName)) {
            browser = playwright.webkit().launch(options);
        } else {
            browser = playwright.chromium().launch(options);
        }

        page = browser.newPage();
        page.setDefaultTimeout(10000);
        page.setDefaultNavigationTimeout(60000);

        base_url = prop.getProperty("qa.base_url");
        if (base_url == null) {
            throw new RuntimeException("'qa.base_url' key config.properties me nahi mili");
        }
    }

    @AfterMethod
    public void tearDown() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}