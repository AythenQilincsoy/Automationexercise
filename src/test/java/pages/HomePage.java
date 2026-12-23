package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class HomePage {

    private final WebDriverWait wait;

    private final By loginLink =
            By.cssSelector("a[href='/login']");

    private final By logoutLink =
            By.cssSelector("a[href='/logout']");

    public HomePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToLoginPage() {
        wait.until(ExpectedConditions
                .elementToBeClickable(loginLink)).click();
    }

    public void logout() {
        wait.until(ExpectedConditions
                .elementToBeClickable(logoutLink)).click();
    }
}