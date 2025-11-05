package src.TS_05;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_037 {
    public static void main(String[] args) {

        WebDriver driver = null;

        try {
            // Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            Actions actions = new Actions(driver);

            // Step 2: Navigate to Biba website
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to Biba homepage successfully.");

            // Step 3: Handle potential popup
            try {
                WebElement closePopup = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(@class,'close') or @aria-label='Close']")));
                closePopup.click();
                System.out.println("Popup closed successfully.");
            } catch (Exception ignored) {
                System.out.println("No popup appeared.");
            }

            // Step 4: Locate Profile icon
            WebElement profileIcon = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//a[contains(@href,'account') or contains(@class,'profile') or @aria-label='profile']")));
            System.out.println("Profile icon found in header.");

            // Step 5: Hover over the Profile icon
            actions.moveToElement(profileIcon).perform();
            System.out.println("Hovered over Profile icon.");

            // Step 6: Capture tooltip text
            Thread.sleep(2000); // small wait for tooltip to appear

            String tooltipText = profileIcon.getAttribute("title");

            if (tooltipText == null || tooltipText.trim().isEmpty()) {
                // Sometimes tooltip is shown via inner text or a separate element
                try {
                    WebElement tooltipElement = driver.findElement(By.xpath("//*[contains(text(),'My Account')]"));
                    tooltipText = tooltipElement.getText();
                } catch (Exception ignored) {}
            }

            System.out.println("Tooltip Text Found: " + tooltipText);

            // Step 7: Validate tooltip text
            if (tooltipText != null && tooltipText.trim().equalsIgnoreCase("My Account")) {
                System.out.println("Test Passed: Tooltip text 'My Account' displayed correctly.");
            } else {
                throw new Exception("Tooltip text not found or incorrect. Expected: 'My Account' but got: " + tooltipText);
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            captureScreenshot(driver, "ProfileTooltip_Fail");
        } finally {
            // Step 8: Close browser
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
                System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
            }
        } catch (IOException ex) {
            System.out.println("Unable to capture screenshot: " + ex.getMessage());
        }
    }
}

