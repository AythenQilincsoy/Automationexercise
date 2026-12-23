package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class ProductDetailsPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By viewProduct =
            By.cssSelector("a[href='/product_details/1']");

    private final By productName =
            By.cssSelector(".product-information h2");

    private final By category =
            By.xpath("//div[@class='product-information']/p[contains(.,'Category:')]");

    private final By price =
            By.cssSelector(".product-information span span");

    private final By availability =
            By.xpath("//p[b[text()='Availability:']]");

    private final By condition =
            By.xpath("//p[b[text()='Condition:']]");

    private final By brand =
            By.xpath("//p[b[text()='Brand:']]");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openProductDetails() {

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(viewProduct));

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                element);

        js.executeScript("arguments[0].click();", element);
        wait.until(ExpectedConditions.urlContains("/product_details/"));
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getCategory() {
        return getText(category);
    }

    public String getPrice() {
        return getText(price);
    }

    public String getAvailability() {
        return getText(availability);
    }

    public String getCondition() {
        return getText(condition);
    }

    public String getBrand() {
        return getText(brand);
    }

    private String getText(By locator) {
        return wait.until(ExpectedConditions
                .visibilityOfElementLocated(locator)).getText();
    }
}