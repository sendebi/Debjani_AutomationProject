package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchPage1 extends Base
{
    private final By searchInput = By.xpath("//*[@id='search-input']");
    private final By cakeItemsLocator = By.xpath("//div[@class='catalogueV2heading'][1]");

    public void OpenUrl(String url)
    {
        driver.get(url);
    }
    public void enterSearchText()
    {
        driver.findElement(searchInput).sendKeys("cake", Keys.ENTER);
    }
    //public String getText()
    //{
       // return driver.findElement(getSearchText).getText();
    //}
    // Return cake WebElements

    public List<WebElement> getAllCakeElements() {
        return driver.findElements(cakeItemsLocator);
    }
}
