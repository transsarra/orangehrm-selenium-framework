package Pages;

import Utility.Waits;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import javax.swing.plaf.synth.Region;

public class LoginPage {

    //driver
    WebDriver driver;
    Waits waiting;
    //Locators
    private By username = By.name("username");
    private By userpassword = By.name("password");
    private By loginbutton = By.xpath("//button[@type='submit']");

    //constructor
    public LoginPage(WebDriver driver)
    {
        this.driver=driver;
        waiting = new Waits(driver);
    }

    // Actions
    public void enterEmail(String user){
        waiting.waitForElement(username);
        driver.findElement(username).clear();
        driver.findElement(username).sendKeys(user);
    }
    public void enterPassword(String password){
        waiting.waitForElement(userpassword);
        driver.findElement(userpassword).clear();
        driver.findElement(userpassword).sendKeys(password);
    }
    public void clickLogin(){
        waiting.waitForElement(loginbutton);
        driver.findElement(loginbutton).click();
    }
    public void Login(String user, String password){
        enterEmail(user);
        enterPassword(password);
        clickLogin();
    }

}
