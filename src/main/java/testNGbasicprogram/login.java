package testNGbasicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class login {
    WebDriver driver;
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://test3-app.brototype.com/signIn");
    }
    @Test
    public void testLogin() throws InterruptedException {
        Thread.sleep(3000);  // generally avoid Thread.sleep, better to use WebDriverWait
        WebElement username = driver.findElement(By.id(":r1:"));
        username.sendKeys("8137064887");

        WebElement password = driver.findElement(By.id(":r3:"));
        password.sendKeys("Sana@123");

        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();

    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}



