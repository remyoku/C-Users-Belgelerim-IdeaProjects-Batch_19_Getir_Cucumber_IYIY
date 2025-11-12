package com.getir.step_definitions;

import com.getir.pages.BasketPage;
import com.getir.pages.HomePage;
import com.getir.pages.LoginPage;
import com.getir.pages.ProductPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

import static com.getir.utils.MobileUtils.getLocatorByText;

public class GetirAddToBasket_StepDefs {

    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();

    BasketPage basketPage = new BasketPage();
    ProductPage productPage = new ProductPage();

    @Given("The user opens the Getir apk and enters credentials {string} and {string}")
    public void the_user_opens_the_getir_apk_and_enters_credentials_and(String username, String password) {
        loginPage.waitUntil(getLocatorByText("username"));
        loginPage.login(username, password);
    }

    @Then("The user verifies home page with {string}")
    public void the_user_verifies_home_page_with(String expectedText) {
        homePage.waitUntil(getLocatorByText("Dondurma"));
        String actualText = homePage.dondurmaCategory.getText();
        Assert.assertEquals(expectedText, actualText);
    }

    @When("The user taps basket button")
    public void the_user_taps_basket_button() {
        homePage.basketBtn.click();
    }

    @Then("The user verifies that the basket is empty with {string}")
    public void the_user_verifies_that_the_basket_is_empty_with(String expectedText) {
        basketPage.waitUntil(getLocatorByText("Basket"));
        String actualText = basketPage.emptyBasketMessage.getText();
        Assert.assertEquals(expectedText, actualText);
    }

    @When("The user returns to the home page")
    public void the_user_returns_to_the_home_page() {
        basketPage.backArrowBtn.click();
    }

    @Then("The user is able to see all category items and verifies that the number of items are {int}")
    public void the_user_is_able_to_see_all_category_items_and_verifies_that_the_number_of_items_are(int expectedListSize) {

        int actualListSize = homePage.getNumberOfMenuItems();
        Assert.assertEquals(expectedListSize, actualListSize);
    }

    @When("The user clicks the {string} category")
    public void the_user_clicks_the_category(String categoryName) {
        homePage.clickToCategory(categoryName);
    }

    @When("The user adds product with name : {string}")
    public void the_user_adds_product_with_name(String productName) {

        productPage.addProductToBasket(productName);
    }
    @Then("The user verifies that {string}")
    public void the_user_verifies_that(String expectedAmount) {
        String actualAmount = basketPage.totalAmount.getText();
        Assert.assertEquals(expectedAmount, actualAmount);
    }

}
