package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Alert extends Base {
    private final By createAccount = By.xpath("//button[text()='Create Account']");
    private final By firstName = By.xpath("//input[@name='firstName']");
    private final By lastName = By.xpath("//input[@name='lastName']");
    private final By emailAddress = By.xpath("//input[@name='email']");
    private final By password = By.xpath("//input[@name='password']");
    private final By confirmPassword = By.xpath("//input[@name='passwordReConfirm']");

    public void clickCreateAccount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement createAccountBtn = wait.until(
                ExpectedConditions.elementToBeClickable(createAccount)
        );

        try {
            // First try normal Selenium click
            createAccountBtn.click();
        } catch (ElementClickInterceptedException e) {
            // If intercepted, scroll and retry
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createAccountBtn);
            try {
                createAccountBtn.click();
            } catch (ElementClickInterceptedException ex) {
                // Last fallback → JavaScript click
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createAccountBtn);
            }
        }
    }
    public void enterFirstName(String fName) {
        driver.findElement(firstName).sendKeys(fName);
    }

    public void enterLastName(String lName) {
        driver.findElement(lastName).sendKeys(lName);
    }

    public void enterEmail(String emailId) {
        driver.findElement(emailAddress).sendKeys(emailId);
    }

    public void enterPassword(String pwd) {
        driver.findElement(password).sendKeys(pwd);
    }

    public void enterConfirmPassword(String confirmPwd) {
        driver.findElement(confirmPassword).sendKeys(confirmPwd);
    }

    // Method to get Alert text
    public String getAlertText() {
        return driver.switchTo().alert().getText();
    }

    public void acceptAlert() {
        driver.switchTo().alert().accept();
    }
}

