package tests.theoryDay3;

import com.microsoft.playwright.*;

public class WaitforSpecificResponse {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/login");

       // Wait for login API response while triggering action
        Response response = page.waitForResponse(
                res -> res.url().contains("/authenticate") && res.status() == 302,
                () -> {
                    page.click("text=Login");
                }
        );

        System.out.println("Response Status: " + response.status());
        System.out.println("Response Body: " + response.text());

        browser.close();
        playwright.close();

    }
    }
