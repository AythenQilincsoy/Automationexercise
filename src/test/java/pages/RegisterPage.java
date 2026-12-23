package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;

public class RegisterPage {

    private final WebDriverWait wait;

    public RegisterPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void startSignup(String name, String email) {
        type(By.name("name"), name);
        type(By.cssSelector("[data-qa='signup-email']"), email);
        click(By.cssSelector("[data-qa='signup-button']"));
    }

    public void fillAccountInformation(String password) {
        click(By.id("id_gender2"));
        type(By.id("password"), password);

        select(By.id("days"), "15");
        select(By.id("months"), "5");
        select(By.id("years"), "2000");
    }

    public void fillAddressInformation() {
        type(By.id("first_name"), "Test");
        type(By.id("last_name"), "User");
        type(By.id("address1"), "Test Street 10");

        select(By.id("country"), "Canada");

        type(By.id("state"), "Ontario");
        type(By.id("city"), "Toronto");
        type(By.id("zipcode"), "12345");
        type(By.id("mobile_number"), "1234567890");
    }

    public void createAccount() {
        click(By.cssSelector("[data-qa='create-account']"));
    }

    public String getAccountCreatedText() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(
                                By.cssSelector("[data-qa='account-created']")))
                .getText();
    }

    public void clickContinue() {
        click(By.cssSelector("[data-qa='continue-button']"));
    }

    private void type(By locator, String value) {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(locator))
                .sendKeys(value);
    }

    private void click(By locator) {
        wait.until(ExpectedConditions
                        .elementToBeClickable(locator))
                .click();
    }

    private void select(By locator, String value) {
        new Select(wait.until(ExpectedConditions
                .visibilityOfElementLocated(locator)))
                .selectByValue(value);
    }
}