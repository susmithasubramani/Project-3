package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class FundsTransferTests extends BaseTest {

    @Test(priority = 1)
    public void transferFundsBetweenAccounts() {
        driver.get(baseUrl + "/transfer");
        driver.findElement(By.id("fromAccount")).sendKeys("Checking");
        driver.findElement(By.id("toAccount")).sendKeys("Savings");
        driver.findElement(By.id("amount")).sendKeys("100");
        driver.findElement(By.id("submitTransfer")).click();
        Assert.assertTrue(driver.getPageSource().contains("Transfer successful"));
    }

    @Test(priority = 2)
    public void transferWithInsufficientBalance() {
        driver.get(baseUrl + "/transfer");
        driver.findElement(By.id("fromAccount")).sendKeys("Checking");
        driver.findElement(By.id("toAccount")).sendKeys("Savings");
        driver.findElement(By.id("amount")).sendKeys("999999");
        driver.findElement(By.id("submitTransfer")).click();
        Assert.assertTrue(driver.getPageSource().contains("Insufficient balance"));
    }
}
