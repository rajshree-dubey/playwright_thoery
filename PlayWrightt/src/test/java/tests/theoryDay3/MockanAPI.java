//package tests.theoryDay3;
//
//import com.microsoft.playwright.*;
//
//public class MockanAPI {
//    public static void main(String[] args) {
//        Playwright playwright = Playwright.create();
//        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//
//        BrowserContext context = browser.newContext();
//        Page page = context.newPage();
//
//        // Intercept login POST request
//        page.route("**/authenticate", route -> {
//
//            System.out.println("Login API intercepted!");
//
//            route.fulfill(new Route.FulfillOptions()
//                    .setStatus(302)
//                    .setHeader("Location", "/secure"));
//        });
//
//        page.navigate("https://the-internet.herokuapp.com/login");
//
//        // Enter WRONG password intentionally
//        page.fill("#username", "tomsmith");
//        page.fill("#password", "WrongPassword");
//        page.click("text=Login");
//
//        page.waitForTimeout(3000);
//
//        System.out.println("Current URL: " + page.url());
//
//        browser.close();
//
//
//    }
//    }
