package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;

public class LoginPage extends Base
{
    By loginScreen = By.xpath("//h3[normalize-space(text())='Kapruka Members']");
    By enterEmail = By.xpath("//*[@id='exampleInputEmail1']");
    By password = By.xpath("//*[@id='exampleInputPassword1']");
    By loginbtn = By.xpath("//input[@type='submit' and @value='Login']");
    By orderhistoryscreen = By.xpath("//b[@class='hedText' and contains(normalize-space(.),'Order History')]");
    By logoutbtn = By.xpath("//div[@class='ex3' and contains(normalize-space(),'Logout')]");

   public void displayLoginscreen()
   {
    Boolean text1 = driver.findElement(loginScreen).isDisplayed();
    System.out.println(text1);
   }
    public void setEnterEmail()
    {
       driver.findElement(enterEmail).sendKeys("dp.test@gmail.com");
    }
    public void setPassword()
    {
        driver.findElement(password).sendKeys("dp123");
    }
    public void setLoginbtn()
    {
       driver.findElement(loginbtn).click();
    }

    public void displayorderhistory()
    {
        Boolean text2 = driver.findElement(orderhistoryscreen).isDisplayed();
        System.out.println(text2);
    }

    public void setLogoutbtn()
{
      Boolean logout = driver.findElement(logoutbtn).isDisplayed();
      System.out.println(logout);
}
}
