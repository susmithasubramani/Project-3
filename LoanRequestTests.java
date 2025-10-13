package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class LoanRequestTests extends BaseTest {

    @Test(priority = 1)
    public void submitValidLoanRequest() {
        driver.get(baseUrl + "/loan");
        driver.findElement(By.id("loanAmount")).sendKeys("5000");
        driver.findElement(By.id("loanType")).sendKeys("Personal");
        driver.findElement(By.id("submitLoan")).click();
        Assert.assertTrue(driver.getPageSource().contains("Loan request submitted"));
    }

    @Test(priority = 2)
    public void submitMissingLoanInformation() {
        driver.get(baseUrl + "/loan");
        driver.findElement(By.id("submitLoan")).click();
        Assert.assertTrue(driver.getPageSource().contains("Required"));
    }

    @Test(priority = 3)
    public void loanRequestExceedingLimit() {
        driver.get(baseUrl + "/loan");
        driver.findElement(By.id("loanAmount")).sendKeys("1000000");
        driver.findElement(By.id("submitLoan")).click();
        Assert.assertTrue(driver.getPageSource().contains("exceeds limit"));
    }
}
