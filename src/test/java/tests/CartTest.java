package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

public class CartTest extends BaseTest {

    LoginPage login;
    InventoryPage inventory;
    CartPage cart;

    @BeforeMethod
    public void setupPages() {
        login = new LoginPage(driver);
        inventory = new InventoryPage(driver);
        cart = new CartPage(driver);

        login.login("standard_user", "secret_sauce");
    }


    @Test(priority = 1)
    public void verifySocialLinks() {

        String mainWindow = driver.getWindowHandle();

        // LinkedIn
        inventory.clickLinkedIn();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(mainWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        Assert.assertTrue(driver.getCurrentUrl().contains("linkedin"));

        driver.close();
        driver.switchTo().window(mainWindow);


        // Facebook
        inventory.clickFacebook();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(mainWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        Assert.assertTrue(driver.getCurrentUrl().contains("facebook"));

        driver.close();
        driver.switchTo().window(mainWindow);


        // X (Twitter)
        inventory.clickTwitter();

        for (String windowHandle : driver.getWindowHandles()) {
            if (!windowHandle.equals(mainWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        Assert.assertTrue(driver.getCurrentUrl().contains("x.com"));

        driver.close();
        driver.switchTo().window(mainWindow);
    }



    @Test(priority = 3)
    public void addThreeSpecificProducts() {

        inventory.addProduct("Sauce Labs Backpack");
        inventory.addProduct("Sauce Labs Bolt T-Shirt");
        inventory.addProduct("Sauce Labs Onesie");

        inventory.clickCart();

        Assert.assertTrue(cart.isProductDisplayed("Sauce Labs Backpack"));
        Assert.assertTrue(cart.isProductDisplayed("Sauce Labs Bolt T-Shirt"));
        Assert.assertTrue(cart.isProductDisplayed("Sauce Labs Onesie"));
    }


    @Test(priority = 4)
    public void removeOneProduct() {

        inventory.addProduct("Sauce Labs Backpack");
        inventory.addProduct("Sauce Labs Bolt T-Shirt");
        inventory.addProduct("Sauce Labs Onesie");

        inventory.clickCart();

        cart.removeProduct("Sauce Labs Bolt T-Shirt");

        driver.navigate().back();

        Assert.assertEquals(
                inventory.getProductButtonText("Sauce Labs Bolt T-Shirt"),
                "Add to cart"
        );

        Assert.assertEquals(
                inventory.getProductButtonText("Sauce Labs Backpack"),
                "Remove"
        );

        Assert.assertEquals(
                inventory.getProductButtonText("Sauce Labs Onesie"),
                "Remove"
        );
    }
}