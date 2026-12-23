import tests.BaseTest;
import pages.HomePage;
import pages.LoginPage;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginTest extends BaseTest {

    @Test(groups = {"ui", "smoke"})
    public void verifyValidLogin() {

        driver.get("https://automationexercise.com/");

        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertNotNull(System.getenv("TEST_EMAIL"), "Email missing");
        Assert.assertNotNull(System.getenv("TEST_PASSWORD"), "Password missing");
        loginPage.loginAs(
                System.getenv("TEST_EMAIL"),
                System.getenv("TEST_PASSWORD"));

        Assert.assertTrue(
                wait.until(ExpectedConditions
                                .visibilityOfElementLocated(
                                        By.xpath("//a[contains(., 'Logged in as')]")))
                        .isDisplayed(),
                "Login failed!");
    }
    @Test(dataProvider = "invalidLoginData",
            groups = {"ui", "regression"})
    public void verifyInvalidLogin(String email, String password) {
            driver.get("https://automationexercise.com/");

            HomePage homePage = new HomePage(driver);
            homePage.goToLoginPage();

            LoginPage loginPage = new LoginPage(driver);
        loginPage.loginAs(email, password);

            Assert.assertEquals(
                    loginPage.getErrorMessage(),
                    "Your email or password is incorrect!",
                    "Error message is incorrect!"
            );
        }
    @Test(groups = {"ui", "regression"})
    public void verifyLogout() {

        driver.get("https://automationexercise.com/");

        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAs(
                System.getenv("TEST_EMAIL"),
                System.getenv("TEST_PASSWORD"));

        homePage.logout();

        Assert.assertTrue(
                wait.until(ExpectedConditions.urlContains("/login")),
                "Logout failed!"
        );
    }
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
                {"wrong@example.com", "Wrong123!"},
                {System.getenv("TEST_EMAIL"), "Wrong123!"},
                {"wrong@example.com", System.getenv("TEST_PASSWORD")}
        };
    }
    }
