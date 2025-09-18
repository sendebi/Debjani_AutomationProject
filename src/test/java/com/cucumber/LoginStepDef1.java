package com.cucumber;

import com.cucumber.Pages.LoginPage1;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef1 extends Base
{
    LoginPage1 loginPage1;
    public LoginStepDef1()
        {
            driver = Hooks.driver;
            loginPage1 = new LoginPage1();
        }
       @When("user is on the login page")
    public void userIsOnTheLoginPage()
    {
        loginPage1.displayloginscreen();
    }
    @Then("user enters {string} and {string}")
    public void userEntersAnd(String username, String password)
    {
    loginPage1.userenter(username,password);
    }

    @And("clicks on Login button")
    public void clicksOnLoginButton()
    {
        loginPage1.loginbutton();
    }
    @Then("user should be directed to order history page")
    public void userShouldBeDirectedToOrderHistoryPage()
    {
        loginPage1.displayorderhistory();
    }
}
