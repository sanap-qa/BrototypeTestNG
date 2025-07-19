package testNGbasicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.time.Duration;

public class testmultiple {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://test3-app.brototype.com/companies");
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test
    public void testAddMultipleCompanies() throws InterruptedException {
        // login
        Thread.sleep(2000);
        driver.findElement(By.id(":r0:")).sendKeys("8137064887");
        driver.findElement(By.id(":r2:")).sendKeys("Sana@123");
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();

        String[][] companyData = {
                {"FirstCompany", "https://one.com", "2025", "https://linkedin.com/company/one"},
                {"SecondCompany", "https://two.com", "2024", "https://linkedin.com/company/two"},
                {"ThirdCompany", "https://three.com", "2023", "https://linkedin.com/company/three"}
        };

        for (String[] company : companyData) {
            // click create
            WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Create')]")));
            createBtn.click();

            // fill inputs using stable XPaths by position
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("(/html/body/div[3]/div[3]/div/div[1]/div/div[1]/div/div/input"))).sendKeys(company[0]);
            driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[1]/div/div[5]/div/input")).sendKeys(company[1]);
            driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[1]/div/div[5]/div/input")).sendKeys(company[2]);
            driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[1]/div/div[7]/div/input")).sendKeys(company[3]);

            // submit
            driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]")).click();

            // confirm
            WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div[3]/div/div[2]/button[2]")));
            confirmBtn.click();

            // click back arrow
            WebElement backArrow = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[.//*[local-name()='svg' and @data-testid='ArrowBackIcon']]")));
            backArrow.click();

            // wait until back on company list
            wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Create')]")));

            Thread.sleep(500);
        }
    }

    @AfterClass
    public void tearDown() {
        // driver.quit();
    }
}

