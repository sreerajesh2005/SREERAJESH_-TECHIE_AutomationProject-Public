package src.TS_04;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_033 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Setup ChromeDriver
        	 System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();

            // Maximize window and set implicit wait
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 1: Navigate to Biba website
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba website successfully.");

            // Step 2: Locate Wishlist icon and verify it’s visible
            WebElement wishlistIcon = driver.findElement(By.xpath("//a[contains(@href,'wishlist') or contains(@class,'wishlist')]"));
            if (wishlistIcon.isDisplayed()) {
                System.out.println("Wishlist icon is visible on the homepage.");
            } else {
                throw new Exception("Wishlist icon not visible on homepage.");
            }

            // Step 3: Click on Wishlist icon
            wishlistIcon.click();
            System.out.println("Clicked on Wishlist icon.");

            // Step 4: Wait for redirection
            Thread.sleep(5000);

            // Step 5: Verify navigation to /wishlist page
            String currentURL = driver.getCurrentUrl();
            if (currentURL.toLowerCase().contains("/wishlist")) {
                System.out.println("Test Passed: Redirected successfully to Wishlist page.");
            } else {
                throw new Exception("Test Failed: Did not navigate to Wishlist page. Current URL: " + currentURL);
            }

            // Step 6: Validate Wishlist page content (checking heading or message)
            if (driver.getPageSource().toLowerCase().contains("wishlist") ||
                driver.findElements(By.xpath("//*[contains(text(),'Wishlist') or contains(text(),'wishlist')]")).size() > 0) {
                System.out.println("Wishlist page content verified successfully.");
            } else {
                throw new Exception("Wishlist page content not found.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "WishlistRedirect_Fail");
        } finally {
            // Ensure browser closes after execution
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Custom Screenshot Capture Method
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

