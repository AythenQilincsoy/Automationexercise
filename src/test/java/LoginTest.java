import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void openWebsite() {
        WebDriver driver = new ChromeDriver();
        driver.get("https://automationexercise.com/");
    }
}