package com.cucumber;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
//import org.jsoup.Connection;
import org.testng.asserts.SoftAssert;

import static org.junit.Assert.assertEquals;

public class APITestStepDef
{
    Response response;
    String baseURL;
    SoftAssert softAssert = new SoftAssert();
    @Given("the API base URL is {string}")
    public void theAPIBaseURLIs(String url)
    {
    baseURL = url;
    }
    @When("I send a GET request to {string}")
    public void send_get_request(String endpoint) {
        response = RestAssured.given()
                .baseUri(baseURL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }
    @Then("the response status code should be {int}")
    public void validate_status_code(int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        assertEquals(expectedStatusCode, response.getStatusCode());
        System.out.println("Checking Status Code -> Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        softAssert.assertEquals(actualStatusCode, expectedStatusCode, " Status Code mismatch!");
    }
}

