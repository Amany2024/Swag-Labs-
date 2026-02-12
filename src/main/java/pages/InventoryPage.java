package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class InventoryPage {

    WebDriver driver;

    @FindBy(className = "title")
    WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(className = "inventory_item")
    List<WebElement> products;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public boolean isCartIconDisplayed() {
        return cartIcon.isDisplayed();
    }

    public int getProductsCount() {
        return products.size();
    }
}
