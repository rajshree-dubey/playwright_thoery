package tests.theoryDay3;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.Test;
import org.testng.annotations.Test;


//Make 5 such tests. Each waits 2 seconds.
//Total expected sequential time: 5 × 2 sec = 10 sec (+ browser overhead)
//🟢 Step 2 – Run Sequentially -testngsequential
//🟢 Step 3 – Run Parallel -testngParallel


public class MeasureRealExecutionTime  {

    Playwright playwright = Playwright.create();
    Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    Page page = browser.newPage();

    @Test
    public void test1() {
        //Navigate to the page.
        page.navigate("https://example.com");

    }

    @Test
    public void test2() {
        page.navigate("https://example.com");
        page.waitForTimeout(2000);
    }

    @Test
    public void test3() {
        page.navigate("https://example.com");
        page.waitForTimeout(2000);
    }

    @Test
    public void test4() {
        page.navigate("https://example.com");
        page.waitForTimeout(2000);
    }

    @Test
    public void test5() {
        page.navigate("https://example.com");
        page.waitForTimeout(2000);
    }
    }
