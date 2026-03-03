package tests.theoryDay3;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class InterceptLogNetworkRequest {

    public static void main(String[] args) {


        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        // Listen to outgoing requests
        page.onRequest(request -> {
            System.out.println(request.method() + "and" + request.url());
        });
        // Listen to responses
        page.onResponse(response -> {
            System.out.println(response.status() + "and" + response.url());
        });

        page.navigate("https://the-internet.herokuapp.com/login");
        page.waitForTimeout(5000);  // just to observe
        browser.close();
        playwright.close();
    }
    }
