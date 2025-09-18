package com.cucumber;

import com.cucumber.Pages.AddtoCartPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AddtocartStepdef extends Base
{
    AddtoCartPage addtocart;
    public AddtocartStepdef()
    {
       driver= Hooks.driver;
       addtocart = new AddtoCartPage();
    }
    @Given("URL is launched and user is on home page")
    public void urlIsLaunchedAndUserIsOnHomePage()
    {
    driver.get("https://www.kapruka.com/");
    }

    @When("user selects one category")
    public void userSelectsOneCategory()
    {
        addtocart.selectCategory();
   }

    @Then("all the products under that category should be displayed")
    public void allTheProductsUnderThatCategoryShouldBeDisplayed()
    {
        addtocart.selectFirstProduct();
    }
    @When("user clicks on a product")
    public void userClicksOnAProduct()
    {
    addtocart.selectFirstProduct();
    }
    @Then("product details should be displayed")
    public void productDetailsShouldBeDisplayed()
    {
        String details = addtocart.getProductDetails();
        System.out.println("Product Details: " + details);
    }

    @When("user clicks on Add to cart button")
    public void userClicksOnAddToCartButton()
    {
        addtocart.clickAddToCart();
    }

    @Then("product should be added to the cart")
    public void productShouldBeAddedToTheCart()
    {
        String popupText = addtocart.verifyProductAddedPopup();
        Assert.assertTrue("Popup not displayed", popupText.contains("Item added to the cart"));
    }

    @When("user clicks on the view cart button")
    public void userClicksOnTheViewCartButton()
    {
        addtocart.clickViewCart();
    }

    @Then("user should be directed to view cart screen and see the products")
    public void userShouldBeDirectedToViewCartScreenAndSeeTheProducts()
    {
        String cartHeader = addtocart.getCartPageHeader();
        Assert.assertEquals("Items in the cart", cartHeader);
    }
}
