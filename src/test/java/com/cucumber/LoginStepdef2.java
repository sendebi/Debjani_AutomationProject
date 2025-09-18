package com.cucumber;
import com.cucumber.Pages.LoginPage;
import com.cucumber.Pages.LoginPage1;
import com.cucumber.commonbase.Base;
import com.cucumber.commonservices.ExcelHelper;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.IOException;
import java.time.Duration;

public class LoginStepdef2 extends Base {

    LoginPage1 loginPage1;
    ExcelHelper excelHelper;
    String actual;
    WebDriverWait wait;

    public LoginStepdef2() {
        driver = Hooks.driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        loginPage1 = new LoginPage1();
        excelHelper = new ExcelHelper();
    }
    @When("User logs in using credentials from excel data")
    public void userLogsInUsingCredentialsFromExcelData()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h3[normalize-space(text())='Kapruka Members']")));
            loginPage1.displayloginscreen();
    }
    @And("read data from excel")
    public void readFromExcel() throws IOException {
        XSSFSheet sheet = excelHelper.getExcelSheetTabData("F:\\Personal\\RD Automation\\Test1.xlsx", "Test1.xlsx", "Sheet1");
        actual = sheet.getRow(2).getCell(2).getStringCellValue();
        int rowsCount = sheet.getPhysicalNumberOfRows();
        System.out.println("Rows count: " + rowsCount);
        String email;
        String password;
        for (int i = 1; i < rowsCount; i++) {
            email = sheet.getRow(i).getCell(1).getStringCellValue();
            password = sheet.getRow(i).getCell(4).getStringCellValue();
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@name='email']")));
            loginPage1.userenter(email,password);
        }
    }

    @Then("data should display from excel")
    public void dataShouldDisplayFromExcel() {
        Assert.assertEquals(actual, "DP test");
    }



}
