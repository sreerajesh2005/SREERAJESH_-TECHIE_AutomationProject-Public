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

public class TC_040 {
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

            // Step 4: Click on Profile Icon
            WebElement profileIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(@href,'account') or contains(@class,'profile') or @aria-label='profile']")));
            profileIcon.click();
            System.out.println("Clicked on Profile icon.");

            // Step 5: Wait for Login Form
            Thread.sleep(4000);

            // Step 6: Locate Email and Password Fields
            WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@type,'email') or @id='login-email']")));
            WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//input[contains(@type,'password') or @id='login-password']")));

            // Step 7: Enter valid credentials
            String validEmail = "dharanimani569@gmail.com";
            String validPassword = "YourPasswordHere"; // 🔒 Replace with valid password
            emailField.clear();
            emailField.sendKeys(validEmail);
            passwordField.clear();
            passwordField.sendKeys(validPassword);
            System.out.println("Entered valid credentials.");

            // Step 8: Click Login Button
            WebElement loginButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Login') or @value='Login']")));
            loginButton.click();
            System.out.println("Clicked on Login button.");

            // Step 9: Wait for redirection after login
            Thread.sleep(6000);

            // Step 10: Verify Successful Login
            boolean isLoggedIn = false;
            try {
                // Profile menu visible or logout link appears
                WebElement accountMenu = driver.findElement(By.xpath("//a[contains(text(),'My Account') or contains(@href,'account')]"));
                if (accountMenu.isDisplayed()) {
                    isLoggedIn = true;
                }
            } catch (Exception ignored) {}

            if (isLoggedIn) {
                System.out.println("Test Passed: User successfully logged in and redirected to account/homepage.");
            } else {
                throw new Exception("Test Failed: User login unsuccessful or not redirected correctly.");
            }

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
            captureScreenshot(driver, "ValidLogin_Fail");
        } finally {
            // Step 11: Close browser regardless of result
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Utility Method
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

