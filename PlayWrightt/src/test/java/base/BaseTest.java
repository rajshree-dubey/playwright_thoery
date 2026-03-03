package base;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;
    @BeforeMethod
    public void setUp(){
        playwright = Playwright.create();

        String browserType = ConfigReader.get("browser");
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));


        BrowserType.LaunchOptions options =
                new BrowserType.LaunchOptions().setHeadless(headless);

        switch (browserType.toLowerCase()) {
            case "firefox":
                browser = playwright.firefox().launch(options);
                break;
            case "webkit":
                browser = playwright.webkit().launch(options);
                break;
            default:
                browser = playwright.chromium().launch(options);
        }

        page = browser.newPage();
        page.onConsoleMessage(msg -> {
            if (msg.type().equals("error")) {
                System.out.println("[BROWSER ERROR] " + msg.text());
            }
        });

    }

    public Page getPage() {
        return page;
    }

    @AfterMethod
    public void tearDown(){
        browser.close();
        playwright.close();
    }
}
