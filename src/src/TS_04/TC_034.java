package src.TS_04;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_034 {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            Actions actions = new Actions(driver);

            // Step 1: Navigate to Biba website
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba website successfully.");

            // Step 2: Close any popups (if present)
            try {
                WebElement popupClose = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@class,'close') or @aria-label='Close']")));
                popupClose.click();
                System.out.println("Closed popup successfully.");
            } catch (Exception ignored) {
                System.out.println("No popup appeared.");
            }

            // Step 3: Search for product “Cotton Kurta”
            WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'search-btn') or @aria-label='Search']")));
            searchIcon.click();

            WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[@id='search-input' or @placeholder='Search']")));
            searchBox.sendKeys("Cotton Kurta", Keys.ENTER);
            System.out.println("Search initiated for product: Cotton Kurta");

            // Step 4: Wait for results and click first product
            WebElement product = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("(//div[contains(@class,'product') or contains(@class,'product-item')]//a)[1]")));
            actions.moveToElement(product).perform();
            product.click();
            System.out.println("Opened first product page.");

            // Step 5: Wait for product page to load fully
            Thread.sleep(5000);

            // Step 6: Scroll and click the Wishlist (heart) icon
            WebElement wishlistButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(@class,'wishlist') or @aria-label='wishlist']")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", wishlistButton);
            Thread.sleep(1000);
            wishlistButton.click();
            System.out.println("Clicked Wishlist icon on product page.");

            // Step 7: Wait for confirmation or state change
            Thread.sleep(4000);
            if (driver.getPageSource().toLowerCase().contains("added to wishlist") ||
                    driver.findElements(By.xpath("//*[contains(@class,'wishlist-added') or contains(text(),'wishlist')]")).size() > 0) {
                System.out.println("Product successfully added to Wishlist.");
            } else {
                throw new Exception("No confirmation after clicking Wishlist icon.");
            }

            // Step 8: Go to Wishlist page
            WebElement wishlistLink = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(@href,'wishlist')]")));
            wishlistLink.click();
            System.out.println("Navigated to Wishlist page.");

            // Step 9: Verify product presence in Wishlist
            Thread.sleep(5000);
            if (driver.getPageSource().toLowerCase().contains("cotton") ||
                    driver.findElements(By.xpath("//*[contains(text(),'Cotton') or contains(@class,'wishlist-item')]")).size() > 0) {
                System.out.println("Test Passed: Product 'Cotton Kurta' appears in Wishlist.");
            } else {
                throw new Exception("Test Failed: Product not found in Wishlist.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "AddToWishlist_Fail");
        } finally {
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
