package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addToCartButton =
            By.cssSelector(".product-information button.cart");

    private final By viewCart =
            By.cssSelector("#cartModal a[href='/view_cart']");

    private final By productName =
            By.cssSelector("#product-1 .cart_description h4 a");

    private final By productPrice =
            By.cssSelector("#product-1 .cart_price");

    private final By productQuantity =
            By.cssSelector("#product-1 .cart_quantity");

    private final By productTotal =
            By.cssSelector("#product-1 .cart_total");

    private final By deleteButton =
            By.cssSelector("#product-1 .cart_quantity_delete");

    private final By productRow =
            By.id("product-1");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addToCart() {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", element);
    }

    public void openCart() {
        wait.until(ExpectedConditions
                .elementToBeClickable(viewCart)).click();
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getProductQuantity() {
        return getText(productQuantity);
    }

    public String getProductTotal() {
        return getText(productTotal);
    }

    public void removeProduct() {
        wait.until(ExpectedConditions
                .elementToBeClickable(deleteButton)).click();
    }

    public boolean isProductRemoved() {
        return wait.until(ExpectedConditions
                .invisibilityOfElementLocated(productRow));
    }

    private String getText(By locator) {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(locator)).getText();
    }
}