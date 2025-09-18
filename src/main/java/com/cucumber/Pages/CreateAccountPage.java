package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CreateAccountPage extends Base
{
    //private final By profilebutton = By.xpath("div[@class='account-link']/a/svg");
    private final By createAccount =By.xpath("//button[text()='Create Account']");
    private final By showcreateaccountpage = By.xpath("//h3[text()='New Customers']");
    private final By createAccountsubmit = By.xpath("//button[text()='Create Account']");
    private final By firstName = By.xpath("//input[@name='firstName']");
    private final By lastName = By.xpath("//input[@name='lastName']");
    private final By emailAddress = By.xpath("//input[@name='email']");
    private final By password = By.xpath("//input[@name='password']");
    private final By confirmPassword = By.xpath("//input[@name='passwordReConfirm']");
    private final By successmsg = By.xpath("//h3[normalize-space(text())='Congratulations;! Your account has been created.']");
    public void enterFirst()
    {

    driver.findElement(firstName).sendKeys("Bip");
    }
    public void enterLast()
    {
        driver.findElement(lastName).sendKeys("PL");
    }
    public void setEmailAddress()
    {
    driver.findElement(emailAddress).sendKeys("john1.d@gmail.com");
    }
    public void setPassword()
    {
        driver.findElement(password).sendKeys("abc123");
    }
    public void setConfirmPassword()
    {
        driver.findElement(confirmPassword).sendKeys("abc123");
    }
    //public void clickprofileicon()
    //{

        //driver.findElement(profilebutton).click();
    //}
    public void setCreateAccount()
    {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(createAccount));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        btn.click();
        //Thread.sleep(10000);
        //driver.findElement(createAccount).click();
    }
    public void showcustomeraccoutpage()
    {
        String headerText = driver.findElement(showcreateaccountpage).getText();
        System.out.println(headerText);
    }

    public void setCreateAccountsubmit() {

        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        //WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(createAccountsubmit));
        //((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        //btn.click();
        driver.findElement(createAccountsubmit).click();
    }
    public String setSuccessmsg()
    {

       return driver.findElement(successmsg).getText();
    }
}
