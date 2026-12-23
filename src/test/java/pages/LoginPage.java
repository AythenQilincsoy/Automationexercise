package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {

    private final WebDriverWait wait;

    private final By emailInput =
            By.cssSelector("input[data-qa='login-email']");

    private final By passwordInput =
            By.cssSelector("input[data-qa='login-password']");

    private final By loginButton =
            By.cssSelector("button[data-qa='login-button']");
    private final By errorMessage =
            By.xpath("//p[text()='Your email or password is incorrect!']");

    public LoginPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void loginAs(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput))
                .sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput))
                .sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton))
                .click();
    }
    public String getErrorMessage() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(errorMessage))
                .getText();
    }

}