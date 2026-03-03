package tests.theory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.RetryAnalyzer;

public class RetryTest {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium()
                .launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void dynamicLoadingTest() {

        page.navigate("https://the-internet.herokuapp.com/dynamic_loading/1");

        page.click("text=Start");

        // Intentionally NOT waiting properly first time
        // This may fail because element loads after delay

        String text = page.locator("#finish").innerText();

        Assert.assertEquals(text.trim(), "Hello World!");
    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}
