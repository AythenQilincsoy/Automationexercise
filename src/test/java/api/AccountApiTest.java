package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AccountApiTest {
    private String newEmail =
            "test" + System.currentTimeMillis() + "@example.com";
    @BeforeClass
    public void setup() {
        RestAssured.baseURI =
                "https://automationexercise.com/api";
    }

    @Test(groups = {"api", "smoke"})
    public void verifyValidLogin() {

        Response response = RestAssured
                .given()
                .formParam("email", System.getenv("TEST_EMAIL"))
                .formParam("password", System.getenv("TEST_PASSWORD"))
                .when()
                .post("/verifyLogin");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                200, "Response code is incorrect!");

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "User exists!",
                "Login verification failed!");
    }
    @Test(groups = {"api", "regression"}, priority = 1)
    public void verifyCreateAccount() {

        Response response = RestAssured
                .given()
                .formParam("name", "TestUser")
                .formParam("email", newEmail)
                .formParam("password", "Test12345!")
                .formParam("title", "Mrs")
                .formParam("birth_date", "15")
                .formParam("birth_month", "5")
                .formParam("birth_year", "2000")
                .formParam("firstname", "Test")
                .formParam("lastname", "User")
                .formParam("company", "QA")
                .formParam("address1", "Test Street")
                .formParam("address2", "Apartment 1")
                .formParam("country", "Canada")
                .formParam("zipcode", "12345")
                .formParam("state", "Ontario")
                .formParam("city", "Toronto")
                .formParam("mobile_number", "1234567890")
                .when()
                .post("/createAccount");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                201, "Account creation failed!");

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "User created!",
                "Message is incorrect!");
    }
    @Test(groups = {"api", "regression"},
            priority = 2,
            dependsOnMethods = "verifyCreateAccount")
    public void verifyDeleteAccount() {

        Response response = RestAssured
                .given()
                .formParam("email", newEmail)
                .formParam("password", "Test12345!")
                .when()
                .delete("/deleteAccount");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                200, "Account deletion failed!");

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "Account deleted!",
                "Message is incorrect!");
    }
}