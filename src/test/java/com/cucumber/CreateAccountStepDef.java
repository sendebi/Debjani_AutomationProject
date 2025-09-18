package com.cucumber;

import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;
import com.cucumber.Pages.CreateAccountPage;
import com.cucumber.Pages.SearchPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class CreateAccountStepDef extends Base
{
    CreateAccountPage createAccountPage;

    public CreateAccountStepDef()
    {
        driver = Hooks.driver;
        createAccountPage = new CreateAccountPage();

    }

    @When("the user clicks on the profile icon on the right side of the page")
    //public void theUserClicksOnTheProfileIconOnTheRightSideOfThePage() {

      //  createAccountPage.clickprofileicon();
   // }
    @Then("the user should see the Create Account button")
    public void theUserShouldSeeTheCreateAccountButton()
    {
    createAccountPage.showcustomeraccoutpage();
    }

    @When("the user clicks on the Create Account button")
    public void theUserClicksOnTheCreateAccountButton()  {
    createAccountPage.setCreateAccount();
    }

    @Then("the New Customers screen should be displayed")
    public void theNewCustomersScreenShouldBeDisplayed()
    {
    createAccountPage.showcustomeraccoutpage();
    }

    @When("the user enters all required account details")
    public void theUserEntersAllRequiredAccountDetails()
    {
        createAccountPage.enterFirst();
        createAccountPage.enterLast();
        createAccountPage.setEmailAddress();
        createAccountPage.setPassword();
        createAccountPage.setConfirmPassword();
    }
    @And("clicks on the Create Account button")
    public void clicksOnTheCreateAccountButton()  {
        createAccountPage.setCreateAccountsubmit();
    }

    @Then("the account should be created successfully")
    public void theAccountShouldBeCreatedSuccessfully()
    {
        {
            try
            {
                String actualValue = createAccountPage.setSuccessmsg();
                String expectedValue = "Congratulations! Your account has been created";
                Assert.assertEquals(actualValue,expectedValue);
                System.out.println(actualValue);

            } catch (Exception e) {
                ExtentCucumberAdapter.getCurrentStep().fail(e.getMessage());
                //scenario.attach(services.getScreenshot(), ComValidation.IMAGEPNG,scenario.getName());
            }
    }

        }

}
