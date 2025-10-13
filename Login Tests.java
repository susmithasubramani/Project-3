package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class LoginTests extends BaseTest {

    @Test(priority = 1)
    public void verifyValidLogin() {
        driver.findElement(By.id("email")).sendKeys("validuser@test.com");
        driver.findElement(By.id("password")).sendKeys("validPassword123");
        driver.findElement(By.id("submit")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/contacts"));
    }

    @Test(priority = 2)
    public void verifyInvalidPassword() {
        driver.findElement(By.id("email")).sendKeys("validuser@test.com");
        driver.findElement(By.id("password")).sendKeys("wrongpass");
        driver.findElement(By.id("submit")).click();
        Assert.assertTrue(driver.getPageSource().contains("Invalid credentials"));
    }

    @Test(priority = 3)
    public void verifyEmptyFields() {
        driver.findElement(By.id("submit")).click();
        Assert.assertTrue(driver.getPageSource().contains("Email is required"));
    }
}
