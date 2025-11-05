package src.TS_05;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_039 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 2: Navigate to Biba homepage
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba homepage successfully.");

            // Step 3: Handle popup if present
            try {
                WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@class,'close') or @aria-label='Close']")));
                closePopup.click();
                System.out.println("Popup closed successfully.");
            } catch (Exception ignored) {
                System.out.println("No popup appeared.");
            }

            // Step 4: Locate Profile Icon
            WebElement profileIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(@href,'account') or contains(@class,'profile') or @aria-label='profile']")));
            System.out.println("Profile icon located successfully.");

            // Step 5: Click Profile Icon
            profileIcon.click();
            System.out.println("Clicked on Profile icon.");

            // Step 6: Wait for Login Form to appear
            Thread.sleep(4000); // give time for login modal or page to load

            // Step 7: Validate Email Field
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@type,'email') or @id='login-email']")));
            System.out.println("Email field visible.");

            // Step 8: Validate Password Field
            WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@type,'password') or @id='login-password']")));
            System.out.println("Password field visible.");

            // Step 9: Validate Login Button
            WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//button[contains(text(),'Login') or @value='Login']")));
            System.out.println("Login button visible.");

            // Step 10: Final validation
            if (emailField.isDisplayed() && passwordField.isDisplayed() && loginButton.isDisplayed()) {
                System.out.println("Test Passed: Login form with Email, Password, and Login button is visible.");
            } else {
                throw new Exception("Test Failed: Login form fields not displayed properly.");
            }

        } catch (Exception e) {
            System.out.println("❗ Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "LoginFormVisibility_Fail");
        } finally {
            // Step 11: Close browser regardless of result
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

