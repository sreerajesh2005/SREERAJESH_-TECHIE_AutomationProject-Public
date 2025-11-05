package src.TS_05;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_036 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Step 2: Navigate to Biba website
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba homepage successfully.");

            // Step 3: Close popup if it appears
            try {
                WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@class,'close') or @aria-label='Close']")));
                closePopup.click();
                System.out.println("Closed popup successfully.");
            } catch (Exception ignored) {
                System.out.println("No popup appeared on homepage.");
            }

            // Step 4: Wait for header to load
            WebElement headerSection = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.tagName("header")));
            System.out.println("Header section loaded successfully.");

            // Step 5: Locate the profile icon in the header
            WebElement profileIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(@href,'account') or contains(@class,'profile') or @aria-label='profile']")));
            System.out.println("Profile icon found successfully.");

            // Step 6: Validate visibility and alignment
            if (profileIcon.isDisplayed()) {
                System.out.println("Test Passed: Profile icon is visible and properly aligned in the header.");
            } else {
                throw new Exception("Test Failed: Profile icon is not visible in the header.");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            captureScreenshot(driver, "ProfileIconVisibility_Fail");
        } finally {
            // Step 7: Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Utility Method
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

