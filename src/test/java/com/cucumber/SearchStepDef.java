package com.cucumber;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.cucumber.Pages.SearchPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import org.openqa.selenium.WebDriver;

public class SearchStepDef extends Base {

    SearchPage search;

    public SearchStepDef()
    {
        driver = Hooks.driver;
        search = new SearchPage();
    }

    @Given("URL is launched")
    public void urlIsLaunched()
    {
     search.OpenUrl("https://www.kapruka.com/shops/customerAccounts/accountLogin.jsp");
    }

    @When("user enters text to search and click on search button")
    public void userEntersTextToSearchAndClickOnSearchButton()
        {
        search.enterSearchText();
       }

    @Then("user should get the results")
    public void userShouldGetTheResults()
    {
        try
        {
            String actualValue = search.getText();
            String expectedValue = "Silicone Cupcake Molds";
            Assert.assertEquals(actualValue,expectedValue);
            System.out.println(actualValue);

        } catch (Exception e) {
            ExtentCucumberAdapter.getCurrentStep().fail(e.getMessage());
            //scenario.attach(services.getScreenshot(), ComValidation.IMAGEPNG,scenario.getName());
        }
    }


    @When("user enters invalid text to search and click on search button")
    public void userEntersInvalidTextToSearchAndClickOnSearchButton()
        {

        search.enterInvalidText();
                
        }

    @Then("user should see no results message")
    public void userShouldSeeNoResultsMessage()
    {
       String actualValue = search.noResultmsg();
       String expectedValue = "Try again with other search terms..";
        Assert.assertEquals(actualValue,expectedValue);
        System.out.println(actualValue);
    }
}
