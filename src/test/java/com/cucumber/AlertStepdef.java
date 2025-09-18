package com.cucumber;

import com.cucumber.Pages.Alert;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import static org.junit.Assert.assertTrue;

public class AlertStepdef extends Base {

Alert alert;
public AlertStepdef()
{
    driver = Hooks.driver;
    alert = new Alert();
}
    @Given("URL is launched and user is on create account page")
    public void urlIsLaunchedAndUserIsOnCreateAccountPage()
    {
     driver.get("https://www.kapruka.com/shops/customerAccounts/accountNew.jsp?origination=regular");
    }
    @When("user enters invalid details for account creation")
    public void userEntersInvalidDetailsForAccountCreation()
    {
        alert.enterFirstName("Debjani");
        alert.enterLastName("Paul");
        alert.enterEmail("123");
        alert.enterPassword("dptest");
        alert.enterConfirmPassword("dptest1");
        alert.clickCreateAccount();

    }
    @Then("user should see error messages for invalid email and mismatched password")
    public void userShouldSeeErrorMessagesForInvalidEmailAndMismatchedPassword()
    {
        String alertText = alert.getAlertText();
        assertTrue(alertText.contains("Your e-mail address appears to be invalid"));
        assertTrue(alertText.contains("The password you re-typed do not match"));
        alert.acceptAlert();
        System.out.println(alertText);
    }
}
