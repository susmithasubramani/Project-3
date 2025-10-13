package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.BaseTest;

public class NavigationUITests extends BaseTest {

    @Test(priority = 1)
    public void navigateThroughPages() {
        driver.findElement(By.linkText("Accounts")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/accounts"));

        driver.findElement(By.linkText("Transfer")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/transfer"));
    }

    @Test(priority = 2)
    public void verifyLogoRedirectsToHome() {
        driver.get(baseUrl + "/accounts");
        driver.findElement(By.cssSelector("img.siteLogo")).click();
        Assert.assertTrue(driver.getCurrentUrl().contains("/home"));
    }

    @Test(priority = 3)
    public void validateButtonsClickable() {
        driver.get(baseUrl + "/transfer");
        Assert.assertTrue(driver.findElement(By.id("submitTransfer")).isEnabled());
    }
}
