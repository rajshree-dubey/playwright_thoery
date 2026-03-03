package tests.theory;


import com.microsoft.playwright.*;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.Geolocation;

import java.nio.file.Paths;
import java.util.Arrays;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class PermissionPopupSimulation {

    public static void main(String[] args){

        Playwright playwright = Playwright . create ();
        Browser browser = playwright . chromium ().launch(new BrowserType . LaunchOptions ().setHeadless(false));
//        BrowserContext browserContext = browser.newContext();
//        Page page = browserContext.newPage ();
//        //Open any site that asks notification permission
//        page.navigate("https://whatmylocation.com/");
//
//       // 🔹 Step 1 – Run Without Permission
//        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("my current location")).click();

        //🔹 Step 2 – Grant Permission via Context
        BrowserContext browserContext2 = browser.newContext(new Browser.NewContextOptions().setPermissions(Arrays.asList("geolocation")).setGeolocation(new Geolocation(12.9716, 77.5946)));
        Page page2 = browserContext2.newPage();
        page2.navigate("https://whatmylocation.com/");
       // page2.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("my current location")).click();
        // page2.getByText("Show my location").click();
        page2.locator("text=Get My Location").click();

        // Wait for location result to appear
        page2.waitForSelector("text=Latitude");

        // Print location data
        String content = page2.locator("body").innerText();
        System.out.println("Page Content:");

        System.out.println("completed");
        page2.close();
        browser.close();
        playwright.close();

    }
}
