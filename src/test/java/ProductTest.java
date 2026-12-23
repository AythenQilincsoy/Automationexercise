import tests.BaseTest;
import pages.ProductsPage;
import pages.ProductDetailsPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class ProductTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifySearchProduct() {

        driver.get("https://automationexercise.com/");

        ProductsPage productsPage = new ProductsPage(driver);

        productsPage.goToProductsPage();
        closeAdIfPresent();
        productsPage.searchProduct("Jeans");
        closeAdIfPresent();

        Assert.assertTrue(
                productsPage.isSearchTitleDisplayed(),
                "Searched Products title is not displayed!"
        );

        List<WebElement> names = productsPage.getProductNames();

        Assert.assertFalse(
                names.isEmpty(),
                "No products found!"
        );

        for (WebElement name : names) {
            Assert.assertTrue(
                    name.getText().toLowerCase().contains("jeans"),
                    "Incorrect search result: " + name.getText()
            );
        }
    }
    @Test(groups = {"ui", "regression"})
    public void verifyProductDetails() {

        driver.get("https://automationexercise.com/");

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.goToProductsPage();
        closeAdIfPresent();

        ProductDetailsPage details = new ProductDetailsPage(driver);
        details.openProductDetails();
        closeAdIfPresent();
        Assert.assertFalse(details.getProductName().isEmpty(),
                "Product name is missing!");

        Assert.assertTrue(details.getCategory().contains("Category:"),
                "Category is missing!");

        Assert.assertFalse(details.getPrice().isEmpty(),
                "Price is missing!");

        Assert.assertTrue(details.getAvailability().contains("In Stock"),
                "Product is not available!");

        Assert.assertTrue(details.getCondition().contains("New"),
                "Condition is incorrect!");

        Assert.assertFalse(details.getBrand()
                        .replace("Brand:", "").trim().isEmpty(),
                "Brand is missing!");
    }
}