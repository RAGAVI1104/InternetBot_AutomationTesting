
package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private By formAuthLink = By.linkText("Form Authentication");
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By message = By.id("flash");
    private By logoutButton = By.cssSelector("a[href='/logout']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void openLoginPage() {
        try {
            clickElement(formAuthLink);
        } catch (Exception e) {
            throw new RuntimeException("Login page opening failed: " + e.getMessage());
        }
    }

    public void login(String username, String password) {
        try {
            typeText(usernameField, username);
            typeText(passwordField, password);
            clickElement(loginButton);
        } catch (Exception e) {
            throw new RuntimeException("Login action failed: " + e.getMessage());
        }
    }

    public String getMessage() {
        return getText(message);
    }

    public void logout() {
        try {
            clickElement(logoutButton);
        } catch (Exception e) {
            throw new RuntimeException("Logout failed: " + e.getMessage());
        }
    }

    public boolean isLoginPageDisplayed() {
        try {
            return waitForElement(usernameField).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}