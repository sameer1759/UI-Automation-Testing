package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {
    Page page;
    String base_url;
    public LoginPage(Page page,String base_url)
    {
        this.page = page;
        this.base_url= base_url;
    }
    public void LoginToApplication()
    {
        page.navigate(base_url);
        System.out.println(page.title());
        assertThat(page).hasTitle("EventHub — Discover & Book Events");
        page.getByLabel("Email").fill("sameerdukare07@gmail.com");
        page.getByLabel("Password").fill("Sameerbaby07@");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();
    }
}
