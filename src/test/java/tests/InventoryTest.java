package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DataDriven;

public class InventoryTest extends BaseTest {

    @Test
    public void verifyInventoryPageElementsAfterLogin() {
        JSONObject data = DataDriven.jsonReader();
        String username = data.getJSONObject("validUser").getString("username");
        String password = data.getJSONObject("validUser").getString("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        InventoryPage inventoryPage = new InventoryPage(driver);

        Assert.assertEquals(inventoryPage.getPageTitle(),
                "Products", "Page title is incorrect!");

        Assert.assertTrue(inventoryPage.isCartIconDisplayed(),
                "Cart icon is not displayed!");

        Assert.assertEquals(inventoryPage.getProductsCount(),
                6, "Products count is NOT equal to 6!");
    }
}
