package Tests;

import Base.TestBase;
import Pages.LoginPage;
import Pages.LogoutPage;
import Utility.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends TestBase
{
    @Test
    public void Logout() throws InterruptedException{
        LoginPage loginPage = new LoginPage(driver);
        LogoutPage logoutPage= new LogoutPage(driver);
        //call method
        loginPage.Login("Admin","admin123");
        logoutPage.logOut();
        Thread.sleep(2000);
        //Assertion
        By loginbutton = By.xpath("//button[@type='submit']");
        Assert.assertTrue(driver.findElement(loginbutton).isDisplayed());
    }
}
