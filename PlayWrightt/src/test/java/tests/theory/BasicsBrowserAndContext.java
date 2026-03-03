package tests.theory;
import com.microsoft.playwright.*;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class BasicsBrowserAndContext {
    public static void main(String[] args) {

        //Launches Chromium (headed mode)

        Playwright playwrightt = Playwright.create();
        Browser browserr = playwrightt.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browserr.newPage();
        page.navigate("https://example.com");
        browserr.close();
        playwrightt.close();

        //Creates TWO BrowserContexts and Opens one page in each context
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        BrowserContext context1 = browser.newContext();
        BrowserContext context2 = browser.newContext();
        Page page1 = context1.newPage();
        Page page2 = context2.newPage();
        page1.navigate("https://example.com");
        page2.navigate("https://example.com");
        System.out.println("Title from Context 1: " + page1.title());
        System.out.println("Title from Context 1: " + page2.title());
        context1.close();
        playwright.close();



    }
}

