package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.PageLoadStrategy;

public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    protected void closeAdIfPresent() {
        try {
            driver.switchTo().defaultContent();

            for (var frame : driver.findElements(
                    By.tagName("iframe"))) {
                try {
                    driver.switchTo().frame(frame);

                    var buttons = driver.findElements(
                            By.id("dismiss-button"));

                    if (!buttons.isEmpty()) {
                        buttons.get(0).click();
                        return;
                    }
                } finally {
                    driver.switchTo().defaultContent();
                }
            }
        } catch (Exception e) {
            System.out.println("Ad could not be closed");
        } finally {
            driver.switchTo().defaultContent();
        }
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}