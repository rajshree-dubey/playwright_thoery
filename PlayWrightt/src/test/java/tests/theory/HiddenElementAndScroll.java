package tests.theory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import java.nio.file.Paths;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HiddenElementAndScroll {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://the-internet.herokuapp.com/infinite_scroll");

//        Scroll page down
        int scrolls =10;
        int waitTime =100;
        for(int i=0; i<scrolls; i++){
            page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
            page.waitForTimeout(waitTime);// wait for new content to load
        }
        // Count paragraphs
        int totalParagraphs =  page.locator("div.jscroll-added p").count();
        System.out.println("Total paragraph elements loaded: " + totalParagraphs);

        browser.close();
        playwright.close();


    }
    }
