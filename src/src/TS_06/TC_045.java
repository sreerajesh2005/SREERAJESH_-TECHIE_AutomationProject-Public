package src.TS_06;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TC_045 {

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

            // 2️⃣ Navigate to Cart Page
            driver.get("https://www.biba.in/cart/");
            System.out.println("Navigated to Cart Page Successfully");

            // 3️⃣ (Optional) Add items to cart (if needed)
            // This section would depend on site accessibility and structure.

            // 4️⃣ Fetch all item prices in cart
            List<WebElement> priceElements = driver.findElements(By.xpath("//span[contains(@class,'cart-item-price')]"));

            double totalCalculated = 0.0;

            for (WebElement price : priceElements) {
                String priceText = price.getText().replaceAll("[^0-9.]", ""); // remove ₹ and commas
                if (!priceText.isEmpty()) {
                    totalCalculated += Double.parseDouble(priceText);
                }
            }

            // 5️⃣ Get displayed total from cart summary
            WebElement totalElement = driver.findElement(By.xpath("//span[contains(@class,'cart-total-price')]"));
            String totalText = totalElement.getText().replaceAll("[^0-9.]", "");
            double totalDisplayed = Double.parseDouble(totalText);

            System.out.println("Calculated Total: ₹" + totalCalculated);
            System.out.println("Displayed Total: ₹" + totalDisplayed);

            // 6️⃣ Validate total price
            if (Math.abs(totalCalculated - totalDisplayed) < 1) {
                System.out.println("Test Passed: Total price matches sum of individual items.");
            } else {
                System.out.println("Test Failed: Total mismatch detected!");
                throw new Exception("Displayed total does not match calculated total.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "TC_045_TotalCalculationFailure");
        } finally {
            // 7️⃣ Ensure browser closes in all cases
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
