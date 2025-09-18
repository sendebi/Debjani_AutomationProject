package com.cucumber;
import com.cucumber.Pages.SearchPage1;
import com.cucumber.commonbase.Base;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;

public class SearchStepdef1 extends Base
{
SearchPage1 search1;

public SearchStepdef1()
{
    driver = Hooks.driver;
    search1 = new SearchPage1();
}
@Given("User is present on home page")
public void userIsPresentOnHomePage()
    {
    search1.OpenUrl("https://www.kapruka.com/");
    }
    @When("user enters text to search box and press enter")
    public void userEntersTextToSearchBoxAndPressEnter()
    {
        search1.enterSearchText();
    }
  @Then("Verify all items are displayed related to search criteria")
  public void verifyAllItemsAreDisplayedRelatedToSearchCriteria()
{
    // Get all cake elements
    List<WebElement> cakeElements = search1.getAllCakeElements();
    ArrayList<String> cakeNames = new ArrayList<>();
    //We create an ArrayList to store the cake names.ArrayList is chosen because:
    //It dynamically grows as new items are added.
    //  It allows easy access to elements by index (cakeNames.get(0)), making future validations simpler.
    for (WebElement cakeElement : cakeElements)
    {
        cakeNames.add(cakeElement.getText().trim());
    }
    // Convert WebElements into ArrayList
    //This loop iterates through each cakeElement in cakeElements.
    //cakeElement.getText() retrieves the visible text of the WebElement (cake name).
    //trim() removes any unwanted spaces before or after the text.Each cake name is added to the cakeNames ArrayList.
    // Why This Approach?
    // Clean Data: Using trim() ensures no unwanted spaces in the cake names.
    // Simplifying Data Handling: Extracting the names into a String ArrayList makes it easier to apply assertions, sort items, or compare against expected results.

    // Print the cakes (all the cakes)
    System.out.println("Total Cakes Found: " + cakeNames.size());
    for (String cake : cakeNames) {
        System.out.println(cake);
    }
}



}

