import tests.BaseTest;
import pages.ProductsPage;
import pages.ProductDetailsPage;
import pages.CartPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyAddToCart() {

        driver.get("https://automationexercise.com/");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.goToProductsPage();
        closeAdIfPresent();

        ProductDetailsPage details = new ProductDetailsPage(driver);
        details.openProductDetails();
        closeAdIfPresent();

        String expectedName = details.getProductName();
        String expectedPrice = details.getPrice();

        CartPage cartPage = new CartPage(driver);
        cartPage.addToCart();
        cartPage.openCart();

        Assert.assertEquals(cartPage.getProductName(),
                expectedName, "Product name is incorrect!");

        Assert.assertEquals(cartPage.getProductPrice(),
                expectedPrice, "Product price is incorrect!");

        Assert.assertEquals(cartPage.getProductQuantity(),
                "1", "Product quantity is incorrect!");

        Assert.assertEquals(cartPage.getProductTotal(),
                expectedPrice, "Total price is incorrect!");
    }
    @Test(groups = {"ui", "regression"})
    public void verifyRemoveFromCart() {

        driver.get("https://automationexercise.com/");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.goToProductsPage();
        closeAdIfPresent();

        ProductDetailsPage details = new ProductDetailsPage(driver);
        details.openProductDetails();
        closeAdIfPresent();

        String expectedName = details.getProductName();

        CartPage cartPage = new CartPage(driver);
        cartPage.addToCart();
        cartPage.openCart();

        Assert.assertEquals(cartPage.getProductName(),
                expectedName, "Product is incorrect!");

        cartPage.removeProduct();

        Assert.assertTrue(cartPage.isProductRemoved(),
                "Product was not removed!");
    }
}