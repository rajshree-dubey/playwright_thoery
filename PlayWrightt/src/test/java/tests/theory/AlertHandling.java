package tests.theory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AlertHandling {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
        // Register dialog BEFORE click
        //Accept alert
        page.onceDialog(dialog ->{
            System.out.println(dialog.message());
            dialog.accept();
        });
       // Click button
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Click for JS Alert")).click();
        //Assert result text
        assertThat(page.locator("#result")).containsText("You successfully clicked an alert");


        //again register dialoge before clicking on new alert
        page.onceDialog(dialog -> {
            System.out.println(dialog.message());
            dialog.dismiss(); //cancel or acept
        });
        //Click "Click for JS Confirm"
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Click for JS Confirm")).click();
        //Assert result text
        assertThat(page.locator("#result")).containsText("You clicked: Cancel");

        browser.close();
        playwright.close();
    }
}
