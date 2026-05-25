package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.ConfigReader;

public class LoginTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] loginData() {
        return new Object[][]{
                {
                        ConfigReader.getProperty("validUsername"),
                        ConfigReader.getProperty("validPassword"),
                        "success"
                },
                {
                        ConfigReader.getProperty("invalidUsername"),
                        ConfigReader.getProperty("invalidPassword"),
                        "invalid"
                }
        };
    }

    @Test(dataProvider = "loginData")
    public void verifyLoginWithValidAndInvalidCredentials(String username, String password, String type) {
        try {
            LoginPage login = new LoginPage(driver);

            login.openLoginPage();
            login.login(username, password);

            String message = login.getMessage();

            if (type.equals("success")) {
                Assert.assertTrue(message.contains("You logged into a secure area!"),
                        "Success message not displayed");
            } else {
                Assert.assertTrue(message.contains("Your username is invalid!"),
                        "Invalid login error message not displayed");
            }

        } catch (Exception e) {
            Assert.fail("Login test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifySuccessMessageAfterLogin() {
        try {
            LoginPage login = new LoginPage(driver);

            login.openLoginPage();
            login.login(
                    ConfigReader.getProperty("validUsername"),
                    ConfigReader.getProperty("validPassword")
            );

            Assert.assertTrue(login.getMessage().contains("You logged into a secure area!"));

        } catch (Exception e) {
            Assert.fail("Success message test failed: " + e.getMessage());
        }
    }

    @Test
    public void verifyLogoutRedirectsToLoginPage() {
        try {
            LoginPage login = new LoginPage(driver);

            login.openLoginPage();
            login.login(
                    ConfigReader.getProperty("validUsername"),
                    ConfigReader.getProperty("validPassword")
            );

            login.logout();

            Assert.assertTrue(login.isLoginPageDisplayed(),
                    "After logout, login page is not displayed");

        } catch (Exception e) {
            Assert.fail("Logout test failed: " + e.getMessage());
        }
    }
}