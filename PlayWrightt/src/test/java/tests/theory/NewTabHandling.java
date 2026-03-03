package tests.theory;


import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class NewTabHandling {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        //becsuse of mutlipl tab / window
        BrowserContext context = browser.newContext();
        Page page = context.newPage();
        page.navigate("https://the-internet.herokuapp.com/windows");
         // Wait for new tab + click action together
        Page newPage = context.waitForPage(()->{
            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Click Here")).click();
        });
       // Print title of new tab
        System.out.println("New Tab Title: " + newPage.title());
        // Close new tab
        newPage.close();
        // Back to original tab
        System.out.println("Original Tab Title: " + page.title());

        browser.close();
        playwright.close();

    }
    }
