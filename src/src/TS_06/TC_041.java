package src.TS_06;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_041 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            // Step 2: Navigate to Biba Home Page
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba Home Page.");

            // Step 3: Locate the logo on the home page
            WebElement homeLogo = driver.findElement(By.xpath("//img[contains(@src,'logo') or contains(@alt,'Biba')]"));
            Point homeLogoPosition = homeLogo.getLocation();
            Dimension homeLogoSize = homeLogo.getSize();

            System.out.println("Home Logo Position: " + homeLogoPosition);
            System.out.println("Home Logo Size: " + homeLogoSize);

            // Step 4: Navigate to Cart Page
            driver.get("https://www.biba.in/cart/");
            System.out.println("Navigated to Cart Page.");

            // Step 5: Locate the logo on the Cart page
            WebElement cartLogo = driver.findElement(By.xpath("//img[contains(@src,'logo') or contains(@alt,'Biba')]"));
            Point cartLogoPosition = cartLogo.getLocation();
            Dimension cartLogoSize = cartLogo.getSize();

            System.out.println("Cart Logo Position: " + cartLogoPosition);
            System.out.println("Cart Logo Size: " + cartLogoSize);

            // Step 6: Compare logo position and size
            boolean positionMatch = homeLogoPosition.equals(cartLogoPosition);
            boolean sizeMatch = homeLogoSize.equals(cartLogoSize);

            if (positionMatch && sizeMatch) {
                System.out.println("Test Passed: Logo position and size are consistent between Home and Cart pages.");
            } else {
                System.out.println("Test Failed: Logo differs between pages.");
                System.out.println("Home Page - Position: " + homeLogoPosition + ", Size: " + homeLogoSize);
                System.out.println("Cart Page - Position: " + cartLogoPosition + ", Size: " + cartLogoSize);
                throw new Exception("Logo inconsistency detected between Home and Cart pages.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "LogoConsistency_Fail");
        } finally {
            // Step 7: Close browser regardless of result
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Capture Utility
    public static void captureScreenshot(WebDriver driver, String fileName) {
        try {
            if (driver != null) {
                String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dest = new File("C:\\BIBA_Automation_Project\\ErrorShots" + fileName + "_" + timestamp + ".png");
                dest.getParentFile().mkdirs();
                FileHandler.copy(src, dest);
                System.out.println("📸 Screenshot saved at: " + dest.getAbsolutePath());
            }
        } catch (IOException ex) {
            System.out.println("⚠ Unable to capture screenshot: " + ex.getMessage());
        }
    }
}

