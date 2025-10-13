package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class SupportTests extends BaseTest {

    @Test(priority = 1)
    public void submitSupportFormValidData() {
        driver.get(baseUrl + "/support");
        driver.findElement(By.id("name")).sendKeys("John Doe");
        driver.findElement(By.id("email")).sendKeys("john@test.com");
        driver.findElement(By.id("message")).sendKeys("Need help");
        driver.findElement(By.id("submitBtn")).click();
        Assert.assertTrue(driver.getPageSource().contains("Support request submitted"));
    }

    @Test(priority = 2)
    public void submitSupportFormEmptyFields() {
        driver.get(baseUrl + "/support");
        driver.findElement(By.id("submitBtn")).click();
        Assert.assertTrue(driver.getPageSource().contains("Required"));
    }
}
