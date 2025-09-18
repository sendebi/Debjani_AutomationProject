package com.cucumber.Pages;

import com.cucumber.commonbase.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static com.cucumber.commonbase.Base.driver;

public class AddtoCartPage extends Base {
    private WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

       By categoryCakes = By.xpath("//a[normalize-space(.)='Cakes']");
        //By displayproduct = By.xpath("//span[@class='text-blue' and text()='cakes Categories']");
        By firstProduct = By.xpath("(//div[@class='catalogueV2heading'])");
        By productDetailsHeader = By.xpath("//div[@class='blockDelivery imgtags']/h1");
        By addToCartBtn = By.xpath("//*[@id='addtocartbutton']");
        By productAddedPopup = By.xpath("//*[@id='popup__content' and contains(normalize-space(),'Item added to the cart')]");
        By viewCartBtn = By.xpath("//a[contains(@href,'deliveryCartViewPage.jsp') and normalize-space()='View Cart']");
        By cartPageHeader = By.xpath("//div[@class='headingCommon' and normalize-space()='Items in the cart']");
        // Actions
        public void selectCategory()
        {
            WebElement category = wait.until(ExpectedConditions.elementToBeClickable(categoryCakes));
            category.click();
        }

        //public void setDisplayproduct()
        //{
        //Boolean txt = driver.findElement(displayproduct).isDisplayed();
        // System.out.println(txt);
        //}
        public void selectFirstProduct ()
        {
            WebElement product = wait.until(ExpectedConditions.visibilityOfElementLocated(firstProduct));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", product);
            wait.until(ExpectedConditions.elementToBeClickable(product)).click();
        }
        public String getProductDetails ()
        {
            String text1 = wait.until(ExpectedConditions.visibilityOfElementLocated(productDetailsHeader)).getText();
            System.out.println("Product name:" +text1);
            return text1;
        }
        public void clickAddToCart ()
        {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("argument[0].scrollview(true);", addToCartBtn );
            wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        }
        public String verifyProductAddedPopup ()
        {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(productAddedPopup)).getText();
        }
        public void clickViewCart ()
        {
            wait.until(ExpectedConditions.elementToBeClickable(viewCartBtn)).click();
        }
        public String getCartPageHeader () {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(cartPageHeader)).getText();
    }
 }
