package src.TS_03;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_022 {

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // ✅ Step 1: Setup ChromeDriver path
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");

            // ✅ Step 2: Initialize WebDriver
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            System.out.println("Step 1 & 2: Browser launched successfully.");

            // ✅ Step 3: Navigate to the website
            driver.get("https://www.biba.in/");
            System.out.println("Step 3: Navigated to BIBA homepage.");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // ✅ Step 4: Click on search icon (to open search field)
            WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@aria-label,'Search') or contains(@class,'search-icon')]")));
            searchIcon.click();
            System.out.println("Step 4: Search icon clicked.");

            // ✅ Step 5: Locate search field and enter “BIBA”
            WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@class,'form-control') and contains(@class,'search-field')]")));
            searchField.sendKeys("BIBA");
            searchField.submit();
            System.out.println("Step 5: Entered 'BIBA' and submitted search.");

            // ✅ Step 6: Wait for results page to load and verify results
            wait.until(ExpectedConditions.urlContains("search"));
            boolean resultsDisplayed = driver.findElements(By.xpath("//*[contains(text(),'BIBA') or contains(@alt,'BIBA')]")).size() > 0;

            if (resultsDisplayed) {
                System.out.println("Step 6: Test Passed – Products under BIBA brand are displayed.");
            } else {
                throw new Exception("Step 6: Test Failed – No BIBA products found in search results.");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            captureScreenshot(driver, "TS_HDR_03_BrandSearch_Failure");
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
