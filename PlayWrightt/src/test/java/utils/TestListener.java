package utils;

import base.BaseTest;
import com.microsoft.playwright.Page;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Paths;

public class TestListener implements ITestListener{

    @Override
    public void onTestFailure(ITestResult result) {

        Object currentClass = result.getInstance();
        Page page = ((BaseTest) currentClass).getPage();

        String testName = result.getName();

        System.out.println("========== TEST FAILURE ==========");
        System.out.println("[ERROR] Test Name: " + testName);
        System.out.println("[ERROR] Current URL: " + page.url());
        System.out.println("[ERROR] Page Title: " + page.title());

        String screenshotPath = "src/test/resources/screenshots/" + testName + ".png";

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get(screenshotPath))
                .setFullPage(true));

        System.out.println("[ERROR] Screenshot saved at: " + screenshotPath);
        System.out.println("==================================");

    }

}
