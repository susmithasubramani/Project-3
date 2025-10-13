package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class AccountTests extends BaseTest {

    @Test(priority = 1)
    public void viewCheckingAccountSummary() {
        driver.get(baseUrl + "/accounts");
        driver.findElement(By.linkText("Checking")).click();
        Assert.assertTrue(driver.getPageSource().contains("Checking Account Summary"));
    }

    @Test(priority = 2)
    public void viewSavingsAccountSummary() {
        driver.get(baseUrl + "/accounts");
        driver.findElement(By.linkText("Savings")).click();
        Assert.assertTrue(driver.getPageSource().contains("Savings Account Summary"));
    }

    @Test(priority = 3)
    public void viewFullTransactionHistory() {
        driver.get(baseUrl + "/transactions");
        Assert.assertTrue(driver.getPageSource().contains("Transaction History"));
    }
}
