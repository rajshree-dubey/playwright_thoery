package tests.theory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FormInteraction {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/login");

//        Fill username
        page.locator("#username").fill("tomsmith");
//        Fill password
        page.locator("#password").fill("SuperSecretPassword!");
//        Click Login
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
//        Assert success message is visible
        assertThat(page.locator("#flash")).containsText("You logged into a secure area!");
//        Take full page screenshot
        page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("src/test/resources/screenshots/screenshot.png")));


        browser.close();
        playwright.close();



//
//        setFullPage(true)

    }
}
