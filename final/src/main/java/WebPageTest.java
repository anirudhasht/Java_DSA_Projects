import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WebPageTest {
    private static WebDriver driver;
    @BeforeTest
    public void openbrowser() throws InterruptedException{
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        Thread.sleep(1000);
        driver.get("https://jssateb.ac.in/");


    }
    @Test
    public void titleValidationTest(){
        String actual=driver.getTitle();
        String Expected="JSSATE";
        Assert.assertEquals(actual,Expected);
    }
    @AfterTest
    public void closeBrowser() throws InterruptedException{
        Thread.sleep(1000);
        driver.quit();
    }


}
