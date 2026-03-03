package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    //locators
    private String usernameInput = "#username";
    private String passwordInput = "#password";
    private String loginButton = "text=Login";
    private String successMessage = "h4";
    private String errorMessage = "#flash";


    public LoginPage(Page page){
        this.page = page;
    }
    public void navigate() {
        page.navigate("https://the-internet.herokuapp.com/login");
    }

    public void login(String username , String password){
        page.locator(usernameInput).fill(username);
        page.locator(passwordInput).fill(password);
    }

    public String getSuccessMessage() {
        return  page.locator(successMessage).textContent();
    }

    }
