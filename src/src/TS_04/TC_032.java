package src.TS_04;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.interactions.Actions;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_032 {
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

            // Step 2: Locate Wishlist (heart) icon in header
            WebElement wishlistIcon = driver.findElement(By.xpath("//a[contains(@href,'wishlist') or contains(@class,'wishlist')]"));
            if (wishlistIcon.isDisplayed()) {
                System.out.println("Wishlist icon is visible on the homepage.");
            } else {
                throw new Exception("Wishlist icon not visible on homepage.");
            }

            // Step 3: Hover mouse over Wishlist icon
            Actions actions = new Actions(driver);
            actions.moveToElement(wishlistIcon).perform();
            System.out.println("Hovered over Wishlist icon.");

            // Step 4: Validate tooltip display
            Thread.sleep(2000);
            String tooltipText = wishlistIcon.getAttribute("title");

            if (tooltipText != null && tooltipText.contains("Wishlist")) {
                System.out.println("Test Passed: Tooltip displayed correctly as '" + tooltipText + "'");
            } else {
                throw new Exception("Tooltip not displayed or incorrect text.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "WishlistTooltip_Fail");
        } finally {
            // Close browser after execution
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Custom Screenshot Method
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
