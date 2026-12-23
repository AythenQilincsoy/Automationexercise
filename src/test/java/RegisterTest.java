import tests.BaseTest;
import pages.HomePage;
import pages.RegisterPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class RegisterTest extends BaseTest {

    @Test(groups = {"ui", "regression"})
    public void verifyRegisterUser() {

        driver.get("https://automationexercise.com/");

        HomePage homePage = new HomePage(driver);
        homePage.goToLoginPage();

        RegisterPage registerPage = new RegisterPage(driver);

        String name = "TestUser";
        String email = "test" + System.currentTimeMillis() + "@example.com";

        registerPage.startSignup(name, email);
        registerPage.fillAccountInformation("Test12345!");
        registerPage.fillAddressInformation();
        registerPage.createAccount();

        SoftAssert softAssert = new SoftAssert();

        softAssert.assertEquals(
                registerPage.getAccountCreatedText(),
                "ACCOUNT CREATED!",
                "Registration failed!"
        );

        registerPage.clickContinue();
        closeAdIfPresent();

        softAssert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                                By.xpath("//a[contains(., 'Logged in as')]")))
                        .getText().contains(name),
                "User is not logged in!"
        );

        softAssert.assertAll();
    }
}