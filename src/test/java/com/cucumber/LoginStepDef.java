package com.cucumber;

import com.cucumber.Pages.LoginPage;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef extends Base {
    LoginPage login;

    public LoginStepDef()
    {
        driver = Hooks.driver;
        login = new LoginPage();
    }

    @When("Login screen is displayed")
    public void loginScreenIsDisplayed()
    {
    login.displayLoginscreen();
    }

    @Then("Enter correct email address and password")
    public void enterCorrectEmailAddressAndPassword()
    {
    login.setEnterEmail();
    login.setPassword();
    }

    @When("User clicks on the Login button")
    public void userClicksOnTheLoginButton() {
        login.setLoginbtn();

    }

    @Then("login successfully and user is directed to Account view page")
    public void loginSuccessfullyAndUserIsDirectedToAccountViewPage()
    {
        login.setLogoutbtn();
    }
}
