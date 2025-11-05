package src.TS_03;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_023 {

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // ✅ Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            System.out.println("Step 1: Browser launched successfully.");

            // ✅ Step 2: Navigate to BIBA website
            driver.get("https://www.biba.in/");
            System.out.println("Step 2: Navigated to BIBA homepage.");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // ✅ Step 3: Click on Search Icon
            WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@aria-label,'Search') or contains(@class,'search-icon')]")));
            searchIcon.click();
            System.out.println("Step 3: Clicked on Search Icon.");

            // ✅ Step 4: Perform First Search - "Dresses"
            WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@class,'form-control') and contains(@class,'search-field')]")));
            searchField.sendKeys("Dresses");
            searchField.sendKeys(Keys.ENTER);
            System.out.println("Step 4: Performed first search – 'Dresses'.");
            Thread.sleep(4000);

            // ✅ Step 5: Go back to homepage
            driver.navigate().back();
            Thread.sleep(2000);

            // ✅ Step 6: Perform Second Search - "Fragrances"
            searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@aria-label,'Search') or contains(@class,'search-icon')]")));
            searchIcon.click();
            searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@class,'form-control') and contains(@class,'search-field')]")));
            searchField.clear();
            searchField.sendKeys("Fragrances");
            searchField.sendKeys(Keys.ENTER);
            System.out.println("Step 6: Performed second search – 'Fragrances'.");
            Thread.sleep(4000);

            // ✅ Step 7: Return to homepage
            driver.navigate().back();
            Thread.sleep(2000);

            // ✅ Step 8: Click again in search bar (expecting search history dropdown)
            searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@aria-label,'Search') or contains(@class,'search-icon')]")));
            searchIcon.click();
            System.out.println(" Step 8: Opened search bar again to view history.");

            // ✅ Step 9: Check if search history dropdown appears
            boolean historyVisible = driver.findElements(By.xpath(
                    "//ul[contains(@id,'search-history') or contains(@class,'recent') or contains(@class,'history')]/li"))
                    .size() > 0;

            if (historyVisible) {
                System.out.println("Step 9: History dropdown appeared with previously searched terms.");
            } else {
                throw new Exception("Step 9: Search history dropdown not displayed.");
            }

            // ✅ Step 10: Validate if previous terms are present
            java.util.List<WebElement> historyItems = driver.findElements(By.xpath(
                    "//ul[contains(@id,'search-history') or contains(@class,'recent') or contains(@class,'history')]/li"));

            boolean foundDresses = false;
            boolean foundFragrances = false;

            for (WebElement item : historyItems) {
                String text = item.getText();
                System.out.println("Found history item: " + text);
                if (text.toLowerCase().contains("dress")) foundDresses = true;
                if (text.toLowerCase().contains("fragrance")) foundFragrances = true;
            }

            if (foundDresses && foundFragrances) {
                System.out.println("Step 10: Test Passed – Both 'Dresses' and 'Fragrances' appeared in history.");
            } else {
                throw new Exception("Step 10: One or both search terms missing in history dropdown.");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            captureScreenshot(driver, "TS_HDR_03_SearchHistory_Failure");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // ✅ Screenshot Capture Utility
    public static void captureScreenshot(WebDriver driver, String fileName) {
        try {
            if (driver != null) {
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dest = new File("C:\\BIBA_Automation_Project\\ErrorShots" + fileName + "_" + timestamp + ".png");
                dest.getParentFile().mkdirs();
                FileHandler.copy(src, dest);
                System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
            }
        } catch (IOException ex) {
            System.out.println("Unable to capture screenshot: " + ex.getMessage());
        }
    }
}
