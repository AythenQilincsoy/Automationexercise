package api;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ProductApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI =
                "https://automationexercise.com/api";
    }

    @Test(groups = {"api", "smoke"})
    public void verifyGetAllProducts() {

        Response response = RestAssured
                .given()
                .when()
                .get("/productsList");

        Assert.assertEquals(response.statusCode(),
                200, "HTTP status code is incorrect!");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                200, "Response code is incorrect!");

        Assert.assertFalse(
                response.jsonPath().getList("products").isEmpty(),
                "Products list is empty!");
    }
    @Test(groups = {"api", "regression"})
    public void verifyPostAllProducts() {

        Response response = RestAssured
                .given()
                .when()
                .post("/productsList");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                405, "Response code is incorrect!");

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "This request method is not supported.",
                "Error message is incorrect!");
    }
    @Test(groups = {"api", "smoke"})
    public void verifyGetAllBrands() {

        Response response = RestAssured
                .given()
                .when()
                .get("/brandsList");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                200, "Response code is incorrect!");

        Assert.assertFalse(
                response.jsonPath().getList("brands").isEmpty(),
                "Brands list is empty!");
    }
    @Test(groups = {"api", "regression"})
    public void verifyPutAllBrands() {

        Response response = RestAssured
                .given()
                .when()
                .put("/brandsList");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                405, "Response code is incorrect!");

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "This request method is not supported.",
                "Error message is incorrect!");
    }
    @Test(groups = {"api", "regression"})
    public void verifySearchProduct() {

        Response response = RestAssured
                .given()
                .formParam("search_product", "tshirt")
                .when()
                .post("/searchProduct");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                200, "Response code is incorrect!");

        Assert.assertFalse(
                response.jsonPath().getList("products").isEmpty(),
                "Search results are empty!");
    }
    @Test(groups = {"api", "regression"})
    public void verifySearchWithoutParameter() {

        Response response = RestAssured
                .given()
                .when()
                .post("/searchProduct");

        Assert.assertEquals(
                response.jsonPath().getInt("responseCode"),
                400, "Response code is incorrect!");

        Assert.assertEquals(
                response.jsonPath().getString("message"),
                "Bad request, search_product parameter is missing in POST request.",
                "Error message is incorrect!");
    }
}