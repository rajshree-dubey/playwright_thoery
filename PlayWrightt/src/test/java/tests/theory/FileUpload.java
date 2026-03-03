package tests.theory;

import com.microsoft.playwright.*;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


class FileUpload {
    public static void main(String[] args)
    {

        Playwright playwrightt = Playwright . create ();
        Browser browserr = playwrightt . chromium ().launch(new BrowserType . LaunchOptions ().setHeadless(false));
        Page page = browserr . newPage ();
        page.navigate("https://the-internet.herokuapp.com/upload");
        Locator fileUpload = page.locator("#file-upload");
        fileUpload.click();
        //Upload any local file
        fileUpload.setInputFiles(Paths.get("/Users/rajshree/Desktop/IMG_7550.jpg"));
        //Click upload
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Upload")).click();
        //Assert uploaded file name appears
        assertThat(page.locator("#uploaded-files")).hasText("IMG_7550.jpg");
        System.out.println("File uploaded successfully!");

        browserr.close();
        playwrightt.close();
    }
}