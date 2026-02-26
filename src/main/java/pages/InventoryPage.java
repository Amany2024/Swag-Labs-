package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    @FindBy(className = "title")
    WebElement pageTitle;

    @FindBy(className = "shopping_cart_link")
    WebElement cartIcon;

    @FindBy(className = "inventory_item")
    List<WebElement> products;

    // Social Media Icons
    @FindBy(css = ".social_linkedin a")
    WebElement linkedInIcon;

    @FindBy(css = ".social_facebook a")
    WebElement facebookIcon;

    @FindBy(css = ".social_twitter a")
    WebElement twitterIcon;


    public String getPageTitle() {
        return pageTitle.getText();
    }

    public boolean isCartIconDisplayed() {
        return cartIcon.isDisplayed();
    }

    public int getProductsCount() {
        return products.size();
    }

    public void clickCart() {
        cartIcon.click();
    }

    public void clickLinkedIn() {
        linkedInIcon.click();
    }

    public void clickFacebook() {
        facebookIcon.click();
    }

    public void clickTwitter() {
        twitterIcon.click();
    }



    private By productButton(String productName) {
        return By.xpath("//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button");
    }

    public void addProduct(String productName) {
        driver.findElement(productButton(productName)).click();
    }

    public String getProductButtonText(String productName) {
        return driver.findElement(productButton(productName)).getText();
    }
}
