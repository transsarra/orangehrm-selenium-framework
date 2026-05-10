package Tests;

import Base.TestBase;
import Pages.LoginPage;
import Utility.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends TestBase {

    @Test
    public void validLogin() throws InterruptedException{
        LoginPage loginPage= new LoginPage(driver);
        //call method
        loginPage.Login("Admin","admin123");
        //Assertion
        By dashboardtxt= By.tagName("h6");
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(dashboardtxt).isDisplayed());
}
    @Test
    public void InvalidLogin() throws InterruptedException{
        LoginPage loginPage= new LoginPage(driver);
        //call method
        loginPage.Login("Admina","admin124");
        //Assertion
        By errorMsg= By.className("orangehrm-login-error");
        Thread.sleep(2000);
        Assert.assertTrue(driver.findElement(errorMsg).isDisplayed());
    }
}
