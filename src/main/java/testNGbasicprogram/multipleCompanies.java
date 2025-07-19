package testNGbasicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class multipleCompanies {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://test3-app.brototype.com/companies");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testAddMultipleCompanies() throws InterruptedException {
        // login
        Thread.sleep(3000); // let page stabilize
        driver.findElement(By.id(":r0:")).sendKeys("8137064887");
        driver.findElement(By.id(":r2:")).sendKeys("Sana@123");
        driver.findElement(By.xpath("/html/body/div[1]/div[1]/form/button")).click();

        // sample company data
        String[][] companyData = {
                {"gdfgdfgdg", "https://www.citrusinformatics.com/", "2025", "https://linkedin.com/company/citrus-informatics"},
                {"kljkghjhj", "https://www.tcs.com/", "2024", "https://linkedin.com/company/tcs"},
                {"hkjhhj", "https://www.infosys.com/", "2023", "https://linkedin.com/company/infosys"}
        };

        for (String[] company : companyData) {
            // wait for and click Create
            WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(.,'Create')]")));
            createBtn.click();

            // fill the form
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(":r15:"))).sendKeys(company[0]);
            driver.findElement(By.id(":r17:")).sendKeys(company[1]);
            driver.findElement(By.id(":r18:")).sendKeys(company[2]);
            driver.findElement(By.id(":r19:")).sendKeys(company[3]);

            // click submit on create dialog
            driver.findElement(By.xpath("/html/body/div[3]/div[3]/div/div[2]/button[2]")).click();

            // confirm
            WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[4]/div[3]/div/div[2]/button[2]")));
            confirmBtn.click();

//back arrow program
            // click back arrow
            clickBackArrow();

            // optional: short sleep to stabilize
            Thread.sleep(1000);
        }
    }

    /**
     * Helper to handle clicking the back arrow
     * after submitting and confirming
     */
    private void clickBackArrow() throws InterruptedException {
//
        WebElement svgElement = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[local-name()='svg' and @data-testid='ArrowBackIcon']")));

        // scroll to it
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", svgElement);

        // highlight for debug
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid red'", svgElement);

        // attempt to click its parent
        try {
            WebElement clickableParent = svgElement.findElement(By.xpath("./ancestor::button"));
            clickableParent.click();
            System.out.println("clicked back arrow button parent");
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", svgElement);
            System.out.println("clicked back arrow via JS fallback");
        }
//        // ⭐ navigate directly back to the companies list page
//        driver.get("https://test3-app.brototype.com/companies");
//
//        // wait for the page to reload fully
//        wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//button[contains(.,'Create')]")));

        Thread.sleep(2000);  // pause so you see the effect
    }


    @AfterClass
    public void tearDown() {
        // driver.quit();
    }
}
