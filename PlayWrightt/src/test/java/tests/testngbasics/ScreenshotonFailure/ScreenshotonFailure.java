package tests.testngbasics.ScreenshotonFailure;

import base.BaseTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.TestListener;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Listeners(TestListener.class)
//Capture screenshot when assertion fails.
public class ScreenshotonFailure extends BaseTest {
   /* Write login test.
    Intentionally use wrong password.
    Add try-catch or TestNG listener.
    On failure:
    Capture screenshot
    Save with test name */

    @Test
    public void invalidLoginTest() {

        page.navigate("https://the-internet.herokuapp.com/login");
        page.locator("#username").fill("tomsmith");
        //Intentionally use wrong password.
        page.locator("#password").fill("SuperSecretPassword");

        page.click("text=Login");
        // This assertion will fail
        assertThat(page.locator("h4")).hasText("Welcome to the Secure Area. When you are done click logout below.");

    }
}
