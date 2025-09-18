package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SearchPage extends Base
{
    WebDriver wait;
    private By searchInput = By.xpath("//*[@id='search_bar_id']");
    private By getSearchText = By.xpath("//*[normalize-space()='Silicone Cupcake Molds']");
    private By noSearchMsg = By.xpath("//*[@id=\'dfd-tabs-x-410\']/div/div/div[1]");
    //private By cakeItemsLocator = By.xpath("//div[@class='catalogueV2heading'][1]");
    public void OpenUrl(String url)
    {
        driver.get(url);
    }
    public void enterSearchText()
    {
        driver.findElement(searchInput).sendKeys("cake",Keys.ENTER);
    }
    public String getText()
    {
       return driver.findElement(getSearchText).getText();
           }

    public void enterInvalidText()
    {
        //driver.findElement(searchInput).clear();
        driver.findElement(searchInput).sendKeys("ghgjjhkjkkkkkkkkk");
    }
    public String noResultmsg(){
        return driver.findElement(noSearchMsg).getText();
    }

     //public Map<String,String> getCakedetails()
        //{
           // Map<String, String> Cakedetails = new HashMap<>();
            //List<WebElement> items = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(cakeItemsLocator)
            //);
            //for(WebElement cakeItem : items)
            //{
              // String cakeName = cakeItem.findElement(By.xpath("//div[@class='catalogueV2heading'][1]")).getText();
               //String cakePrice = cakeItem.findElement(By.xpath("//div[@class='catalogueV2price'][1]")).getText();
               //Cakedetails.put(cakeName,cakePrice);
            //}
            //return Cakedetails;
       // }


}
