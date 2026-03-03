package tests.thoeryDay2;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class FlakySimulation {
    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        //Navigate to the page.
        page.navigate("https://the-internet.herokuapp.com/dynamic_loading/2");
        //Click “Start”.
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Start")).click();
        //Immediately try to read the text inside #finish.
        String text = page.locator("#finish h4").textContent();
        System.out.println(text);
        System.out.println("nothing");

        //above is pasisng because of any wait because playwright auto waits is working for this already
        page.locator("#finish h4").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(3000));
        assertThat(page.locator("#finish h4")).hasText("Hello World!");
        browser.close();
        playwright.close();

//                Do NOT use wait.
//
//                Observe failure.
    }
    }
