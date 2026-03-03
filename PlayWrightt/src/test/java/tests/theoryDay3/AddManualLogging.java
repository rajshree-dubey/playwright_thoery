package tests.theoryDay3;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.Test;
import utils.LoggerUtil;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AddManualLogging {


@Test
    public void loginTest() {

    LoggerUtil.info("Test Started: loginTest");
    Playwright playwright = Playwright.create();
    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    Page page = browser.newPage();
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
