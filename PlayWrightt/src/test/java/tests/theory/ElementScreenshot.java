package tests.theory;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.ScreenshotType;
import org.testng.Assert;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class ElementScreenshot {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://example.com");
        //Take screenshot of only the heading element.
        page.locator("h1").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("src/test/resources/screenshots/screenshotElement.png")));
        assertThat(page.locator("h1")).containsText("Example Domain");
        System.out.println(page.locator("h1").textContent());
//        OR  //Take screenshot of only the heading element.
//        Locator heading = page.locator("h1");
//        heading.screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("src/test/resources/screenshots/screenshotElement.png")));
//        assertThat(heading).containsText("Example Domain");

        browser.close();
        playwright.close();
    }
    }
