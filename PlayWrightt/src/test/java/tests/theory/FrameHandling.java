package tests.theory;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FrameHandling {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/iframe");
        //Switch to iframe -using frame name
        Frame framelocator = page.frame("mce_0_ifr");
        //Clear existing text
        framelocator.locator("#tinymce").click();
        // Select all existing text and delete
        page.keyboard().press("Meta+A");   // Mac
        page.keyboard().press("Delete");
        //Enter your name
        page.keyboard().type("rajshree");
        //Print text from inside frame
        String textInsideFrame = framelocator.locator("#tinymce").textContent();
        System.out.println("Text inside iframe: " + textInsideFrame);
        //Switch back to main page
        // No need to switch back explicitly — just use page.locator()

        //Assert heading outside frame
        assertThat(page.locator("h3")).hasText("An iFrame containing the TinyMCE WYSIWYG Editor");
        browser.close();
        playwright.close();
    }
    }
