package tests.pageObjectModel;

import base.BaseTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.TestListener;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@Listeners(TestListener.class)
public class SimplePOM extends BaseTest {

    @Test
    public void logintest(){
        LoginPage login = new LoginPage(page);
        login.navigate();
        login.login("tomsmith", "SuperSecretPassword!");

        assertThat(page.locator("h4"))
                .hasText("Welcome to the Secure Area. When you are done click logout below.");


    }
}
