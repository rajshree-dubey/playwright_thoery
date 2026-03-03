package tests.theoryDay3;

import base.BaseTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import utils.LoggerUtil;
import utils.TestListener;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Listeners(TestListener.class)
public class LogFailureContext extends BaseTest {

    /*🎯 Goal
    When test fails, automatically log:
    Test name
    Current URL
    Page title
    Console errors (if any)
    Screenshot location
    All inside your TestListener. */

    @Test
    public void loginTestBrowserFailureLog() {
        LoggerUtil.info("Test Started: loginTest");
        page.navigate("https://the-internet.herokuapp.com/loin");

    }

    @Test
    public void loginTestOtherFailureLog() {
        LoggerUtil.info("Test Started: loginTest");
        page.navigate("https://the-internet.herokuapp.com/login");
        page.fill("#username", "tomsmith");
        page.fill("#password", "WrongPassword");
        LoggerUtil.info("Entered Password");
        page.click("text=Login");
        LoggerUtil.info("Clicked Login Button");

        assertThat(page.locator("#flash"))
                .containsText("Your password is invalid!");
        LoggerUtil.info("Test Completed Successfully");

    }
}
