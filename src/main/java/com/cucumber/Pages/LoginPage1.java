package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import junit.framework.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage1 extends Base
{
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

By loginscreen = By.xpath("//h3[normalize-space(text())='Kapruka Members']");
By email = By.id("exampleInputEmail1");
By passwordinput = By.id("exampleInputPassword1");
By loginbtn = By.xpath("//input[@type='submit' and @value='Login']");
By orderhistoryscreen = By.xpath("//b[@class='hedText' and contains(normalize-space(.),'Order History')]");

public void displayloginscreen()
{
    WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(loginscreen));
    System.out.println("Login Screen Header: " + header.getText());
}
public void userenter(String username, String password)
{
    wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(username);
    wait.until(ExpectedConditions.visibilityOfElementLocated(passwordinput)).sendKeys(password);
    driver.findElement(email).sendKeys(username);
    driver.findElement(passwordinput).sendKeys(password);
}
public void loginbutton()
{
    driver.findElement(loginbtn).click();
}

public void displayorderhistory()
{
    WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(orderhistoryscreen));
    System.out.println("Order History Visible: " + element.isDisplayed());
    //Boolean text2 = driver.findElement(orderhistoryscreen).isDisplayed();
    //System.out.println(text2);
    }

}
