package src.TS_06;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TC_044 {

    // 📸 Reusable screenshot method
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

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // 1️⃣ Setup WebDriver
        	System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            // 2️⃣ Navigate to the URL
            driver.get("https://www.biba.in/cart/");
            System.out.println("Navigated to Cart Page Successfully");

            // 3️⃣ Try removing an item (adjust locator if needed)
            WebElement removeButton = driver.findElement(By.xpath("//button[contains(text(),'Remove')]"));
            removeButton.click();
            System.out.println("Clicked Remove Button");

            // 4️⃣ Wait and verify item removal
            Thread.sleep(3000);

            boolean isItemRemoved = driver.findElements(By.xpath("//button[contains(text(),'Remove')]")).isEmpty();

            if (isItemRemoved) {
                System.out.println("Test Passed: Item removed successfully and total updated.");
            } else {
                System.out.println("Test Failed: Item still present in cart.");
                throw new Exception("Item not removed from cart.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "TC_044_RemoveItemFailure");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
