package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.List;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    // Locators
    By cartItems = By.className("cart_item");
    By cartItemNames = By.className("inventory_item_name");

    // Dynamic remove button by product name
    public By removeButton(String productName){
        return By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='cart_item']//button");
    }

    // Actions
    public int getNumberOfItems(){
        List items = driver.findElements(cartItems);
        return items.size();
    }

    public boolean isProductDisplayed(String productName){
        return driver.findElement(By.xpath("//div[text()='"+productName+"']")).isDisplayed();
    }

    public void removeProduct(String productName){
        driver.findElement(removeButton(productName)).click();
    }
}
