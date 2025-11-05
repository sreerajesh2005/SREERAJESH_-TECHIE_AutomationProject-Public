package src.TS_06;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_042 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 2: Go to Biba home page
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba home page.");

            // Step 3: Search for the product “Kurta A”
            WebElement searchBox = driver.findElement(By.id("search-input"));
            searchBox.sendKeys("Kurta");
            WebElement searchButton = driver.findElement(By.xpath("//button[@type='submit' or contains(@class,'search-btn')]"));
            searchButton.click();
            System.out.println("Searching for product: Kurta");

            Thread.sleep(5000); // wait for search results to load

            // Step 4: Click the first product from search results
            WebElement firstProduct = driver.findElement(By.xpath("(//a[contains(@href,'product')])[1]"));
            firstProduct.click();
            System.out.println("Opened first product page.");

            Thread.sleep(5000); // wait for product details page to load

            // Step 5: Select available size if displayed
            try {
                WebElement sizeOption = driver.findElement(By.xpath("(//div[contains(@class,'size') or //span[contains(text(),'M')]])[1]"));
                sizeOption.click();
                System.out.println("Selected product size.");
            } catch (NoSuchElementException e) {
                System.out.println("No size selection required for this product.");
            }

            // Step 6: Click “Add to Cart” button
            WebElement addToCartButton = driver.findElement(By.xpath("//button[contains(text(),'Add to Cart') or contains(@class,'add-to-cart')]"));
            addToCartButton.click();
            System.out.println("Clicked on 'Add to Cart'.");

            Thread.sleep(5000); // wait for cart update

            // Step 7: Navigate to the Cart page
            driver.get("https://www.biba.in/cart/");
            System.out.println("Navigated to Cart page.");

            Thread.sleep(5000);

            // Step 8: Verify if the item appears in cart
            if (driver.getPageSource().toLowerCase().contains("kurta")) {
                System.out.println("Test Passed: Product 'Kurta' successfully added to cart.");
            } else {
                throw new Exception("Test Failed: Product not found in cart.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "AddToCart_Fail");
        } finally {
            // Step 9: Close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Utility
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
