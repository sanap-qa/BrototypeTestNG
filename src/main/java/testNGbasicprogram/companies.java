package testNGbasicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class companies {
    WebDriver driver;
    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://test3-app.brototype.com/companies");
    }
    @Test
    public void testLogin() throws InterruptedException {
        Thread.sleep(3000);  // generally avoid Thread.sleep, better to use WebDriverWait
        WebElement username = driver.findElement(By.id(":r0:"));
        username.sendKeys("8137064887");

        WebElement password = driver.findElement(By.id(":r2:"));
        password.sendKeys("Sana@123");

        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Create')]")
        ));
        createBtn.click();
        driver.findElement(By.id(":r15:")).sendKeys("fdgdfgdg");
        driver.findElement(By.id(":r17:")).sendKeys("https://www.citrusinformatics.com/");
        driver.findElement(By.id(":r18:")).sendKeys("2025");
        driver.findElement(By.id(":r19:")).sendKeys("https://www.linkedin.com/company/citrus-informatics-india-pvt-ltd/posts/?feedView=all");
        driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]")).click();
        WebDriverWait wait1 = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        driver.findElement(By.xpath("/html/body/div[4]/div[3]/div/div[2]/button[2]")).click();
        // wait for SVG
        WebElement svgElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[name()='svg' and @data-testid='ArrowBackIcon']")
        ));

        try {
            WebElement clickableParent = svgElement.findElement(By.xpath("./ancestor::button"));
            clickableParent.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", svgElement);
        }






    }

    @AfterClass
    public void tearDown() {
//        driver.quit();
    }
}

