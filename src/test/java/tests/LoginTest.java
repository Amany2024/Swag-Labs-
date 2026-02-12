package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.DataDriven;

public class LoginTest extends BaseTest {

    @Test
    public void verifySuccessfulLogin() {
        JSONObject data = DataDriven.jsonReader();
        String username = data.getJSONObject("validUser").getString("username");
        String password = data.getJSONObject("validUser").getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "User was NOT redirected to Inventory page!");
    }

    @Test
    public void verifyInvalidLogin() {
        JSONObject data = DataDriven.jsonReader();
        String username = data.getJSONObject("invalidUser").getString("username");
        String password = data.getJSONObject("invalidUser").getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("Username and password do not match"),
                "Error message is incorrect!");
    }

    @Test
    public void verifyLoginWithoutPassword() {
        JSONObject data = DataDriven.jsonReader();
        String username = data.getJSONObject("noPasswordUser").getString("username");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername(username);
        loginPage.enterPassword("");
        loginPage.clickLogin();

        String actualError = loginPage.getErrorMessage();
        Assert.assertTrue(actualError.contains("Password is required"),
                "Expected 'Password is required' error not displayed!");
    }
}
