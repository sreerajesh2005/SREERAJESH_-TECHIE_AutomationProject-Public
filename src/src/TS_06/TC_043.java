package src.TS_06;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.OutputType;

public class TC_043 {

    public static void main(String[] args) {
        WebDriver driver = null;
        try {
            // ✅ Set up WebDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            // ✅ Step 1: Go to Biba Cart URL
            driver.get("https://www.biba.in/cart/");
            System.out.println("Navigated to Biba Cart page successfully.");

            // ✅ Step 2: Navigate to first product (Kurta A)
            driver.navigate().to("https://www.biba.in/kurta");
            WebElement firstProduct = driver.findElement(By.xpath("(//a[contains(@class,'product-name')])[1]"));
            firstProduct.click();
            System.out.println("Opened first product (Kurta A).");

            // ✅ Step 3: Select size if available
            try {
                WebElement sizeOption = driver.findElement(By.xpath("(//div[contains(@class,'size-item')])[1]"));
                sizeOption.click();
                System.out.println("Size selected for first product.");
            } catch (NoSuchElementException e) {
                System.out.println("No size option available for Kurta A.");
            }

            // ✅ Step 4: Add to Cart
            WebElement addToCart = driver.findElement(By.xpath("//button[contains(text(),'Add to Bag')]"));
            addToCart.click();
            System.out.println("First product added to cart.");

            // ✅ Step 5: Add another product (Kurta B)
            driver.navigate().to("https://www.biba.in/kurta");
            WebElement secondProduct = driver.findElement(By.xpath("(//a[contains(@class,'product-name')])[2]"));
            secondProduct.click();
            System.out.println("Opened second product (Kurta B).");

            try {
                WebElement sizeOption2 = driver.findElement(By.xpath("(//div[contains(@class,'size-item')])[1]"));
                sizeOption2.click();
                System.out.println("Size selected for second product.");
            } catch (NoSuchElementException e) {
                System.out.println("No size option available for Kurta B.");
            }

            WebElement addToCart2 = driver.findElement(By.xpath("//button[contains(text(),'Add to Bag')]"));
            addToCart2.click();
            System.out.println("Second product added to cart.");

            // ✅ Step 6: Verify multiple items in cart
            driver.navigate().to("https://www.biba.in/cart/");
            Thread.sleep(4000);

            List<WebElement> cartItems = driver.findElements(By.xpath("//div[contains(@class,'cart-item')]"));
            if (cartItems.size() >= 2) {
                System.out.println("Test Passed: Multiple items successfully added to the cart.");
            } else {
                throw new Exception("Test Failed: Not all items are visible in the cart.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred during test: " + e.getMessage());

            // ✅ Capture screenshot on failure
            try {
                if (driver != null) {
                    File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                    File destination = new File("C:\\BIBA_Automation_Project\\ErrorShots");
                    destination.getParentFile().mkdirs(); // Ensure folder exists
                    Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("Screenshot captured for failed test case at: " + destination.getAbsolutePath());
                }
            } catch (IOException io) {
                System.out.println("Failed to capture screenshot: " + io.getMessage());
            }

        } finally {
            // ✅ Ensure browser closes properly
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
