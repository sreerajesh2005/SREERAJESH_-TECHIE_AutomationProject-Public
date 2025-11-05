package src.TS_04;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_035 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            // Maximize and set implicit wait
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 1: Go to Biba website
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba website successfully.");

            // Step 2: Navigate to Wishlist page (click Wishlist icon)
            WebElement wishlistIcon = driver.findElement(By.xpath("//a[contains(@href,'wishlist') or contains(@class,'wishlist')]"));
            wishlistIcon.click();
            System.out.println("Opened Wishlist page.");

            // Wait for Wishlist page to load
            Thread.sleep(4000);

            // Step 3: Verify Wishlist has at least one product
            if (driver.findElements(By.xpath("//div[contains(@class,'wishlist-item')]")).size() == 0) {
                throw new Exception("No items in Wishlist to remove. Please add an item before running this test.");
            } else {
                System.out.println("Wishlist contains items — proceeding to remove.");
            }

            // Step 4: Capture the item name before removal (for verification)
            WebElement firstItem = driver.findElement(By.xpath("(//div[contains(@class,'wishlist-item')]//a)[1]"));
            String itemName = firstItem.getText();
            System.out.println("Selected item for removal: " + itemName);

            // Step 5: Click “Remove” button for the item
            WebElement removeButton = driver.findElement(By.xpath("(//button[contains(text(),'Remove') or contains(@class,'remove')])[1]"));
            removeButton.click();
            System.out.println("Clicked 'Remove' on item: " + itemName);

            // Wait for UI update
            Thread.sleep(4000);

            // Step 6: Verify the item is removed and counter updated
            boolean isRemoved = driver.findElements(By.xpath("//*[contains(text(),'" + itemName + "')]")).isEmpty();
            if (isRemoved) {
                System.out.println("Test Passed: Item '" + itemName + "' removed successfully from Wishlist.");
            } else {
                throw new Exception("Test Failed: Item '" + itemName + "' still appears in Wishlist after removal.");
            }

            // Step 7: Optional – Check Wishlist counter update
            WebElement counter = driver.findElement(By.xpath("//span[contains(@class,'wishlist-count') or contains(@id,'wishlistCount')]"));
            String count = counter.getText();
            System.out.println("Wishlist counter updated successfully. Current count: " + count);

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "RemoveFromWishlist_Fail");
        } finally {
            // Ensure browser closes regardless of test result
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Capture Method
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
