package tests.thoeryDay2;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class MultipleContextUsers {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
       // Create Context A → Login successfully.
        BrowserContext contextA = browser.newContext();
        Page page = contextA.newPage();
        page.navigate("https://the-internet.herokuapp.com/login");
        page.locator("#username").fill("tomsmith");
        page.locator("#password").fill("SuperSecretPassword!");
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login")).click();
        String title = page.locator("h4").textContent();
        System.out.println(title);
        assertThat(page.locator("h4")).hasText("Welcome to the Secure Area. When you are done click logout below.");

        //Create Context B → DO NOT login.
        BrowserContext contextB = browser.newContext();
        Page pageB = contextB.newPage();
        pageB.navigate("https://the-internet.herokuapp.com/secure");
        //Try accessing secure page in Context B.
        String title1 = pageB.locator("h4").textContent();
        System.out.println(title1);
        assertThat(pageB.locator("h4")).hasText("Welcome to the Secure Area. When you are done click logout below.");

        contextA.close();
        browser.close();
        playwright.close();

    }
    }
