package tests.testngbasics.parallelRun;

import com.microsoft.playwright.*;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Test2 {
    @Test
    public void herokuapp() {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        //Navigate to the page.
        page.navigate("https://the-internet.herokuapp.com/login");
        browser.close();
        playwright.close();

    }
}
