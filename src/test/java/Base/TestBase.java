package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class TestBase {
    protected WebDriver driver;
    @BeforeTest
    public void setUp()
    {
        driver = new ChromeDriver();
        //access the page to test
        driver.get("https://opensource-demo.orangehrmlive.com/");
        //maximize the window
        driver.manage().window().maximize();
    }
    @AfterTest
    public void tearDown()
    {
        driver.quit();
    }
}
