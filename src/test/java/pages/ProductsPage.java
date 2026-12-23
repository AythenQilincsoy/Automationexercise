package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import java.util.List;

public class ProductsPage {

    private final WebDriverWait wait;

    private final By productsLink =
            By.cssSelector("a[href='/products']");

    private final By searchInput =
            By.id("search_product");

    private final By searchButton =
            By.id("submit_search");

    private final By searchedProductsTitle =
            By.xpath("//h2[text()='Searched Products']");

    private final By productNames =
            By.cssSelector(".features_items .productinfo p");

    public ProductsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToProductsPage() {
        wait.until(ExpectedConditions
                .elementToBeClickable(productsLink)).click();
    }

    public void searchProduct(String product) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(searchInput))
                .sendKeys(product);

        wait.until(ExpectedConditions
                .elementToBeClickable(searchButton)).click();
    }

    public boolean isSearchTitleDisplayed() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(searchedProductsTitle))
                .isDisplayed();
    }

    public List<WebElement> getProductNames() {
        return wait.until(ExpectedConditions
                .visibilityOfAllElementsLocatedBy(productNames));
    }
}