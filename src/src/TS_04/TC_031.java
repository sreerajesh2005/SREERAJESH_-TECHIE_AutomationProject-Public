package src.TS_04;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class TC_031 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // ✅ Setup ChromeDriver path
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();

            // ✅ Maximize browser and implicit wait
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // ✅ Step 1: Navigate to Biba website
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba homepage.");

            // ✅ Step 2: Locate Wishlist icon in header
            WebElement wishlistIcon = driver.findElement(By.xpath("//a[contains(@href,'wishlist') or contains(@class,'wishlist')]"));
            if (wishlistIcon.isDisplayed()) {
                System.out.println("Wishlist icon is visible on the homepage.");
            } else {
                throw new Exception("Wishlist icon not visible on homepage.");
            }

            // ✅ Step 3: Navigate to Kurtas page
            driver.navigate().to("https://www.biba.in/kurtas");
            Thread.sleep(3000);

            WebElement wishlistOnKurtas = driver.findElement(By.xpath("//a[contains(@href,'wishlist') or contains(@class,'wishlist')]"));
            if (wishlistOnKurtas.isDisplayed()) {
                System.out.println("Wishlist icon is visible on the Kurtas page.");
            } else {
                throw new Exception("Wishlist icon not visible on Kurtas page.");
            }

            // ✅ Step 4: Navigate to Cart page
            driver.navigate().to("https://www.biba.in/cart");
            Thread.sleep(3000);

            WebElement wishlistOnCart = driver.findElement(By.xpath("//a[contains(@href,'wishlist') or contains(@class,'wishlist')]"));
            if (wishlistOnCart.isDisplayed()) {
                System.out.println("Wishlist icon is visible on the Cart page.");
            } else {
                throw new Exception("Wishlist icon not visible on Cart page.");
            }

            // ✅ Step 5: Final confirmation
            System.out.println("Test Passed: Wishlist icon is consistently visible on all pages.");

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());

            // ✅ Screenshot on failure
            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);
                File dest = new File("C:\\BIBA_Automation_Project\\ErrorShots");
                dest.getParentFile().mkdirs(); // ensure folder exists
                FileHandler.copy(src, dest);
                System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
            } catch (IOException ioException) {
                System.out.println("Screenshot save failed: " + ioException.getMessage());
            }

        } finally {
            // ✅ Always close browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }
}
