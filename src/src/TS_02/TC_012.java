package src.TS_02;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;

public class TC_012 {

    public static void main(String[] args) {
        ChromeDriver driver = null;

        try {
            // Step 1: Setup Chrome Driver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 2: Navigate to BIBA homepage
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to https://www.biba.in/");

            // Step 3: Locate the country/shipping dropdown
            By dropdownLocator = By.cssSelector("div.header-country-selector, div.ship-to-wrapper, .ship-to");
            WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
            System.out.println("Shipping/Country dropdown is visible in the header.");

            // Step 4: Click dropdown to expand
            dropdown.click();
            Thread.sleep(2000);

            // Step 5: Verify dropdown expansion by checking if list items are visible
            By optionsLocator = By.cssSelector(".ship-to__dropdown li, .ship-to__dropdown a");
            List<WebElement> options = driver.findElements(optionsLocator);

            if (options.isEmpty()) {
                throw new Exception("Dropdown did not expand – no country options visible.");
            } else {
                System.out.println("Dropdown expanded successfully. Found " + options.size() + " options.");
            }

            // Step 6: Click dropdown again to collapse (if applicable)
            dropdown.click();
            Thread.sleep(2000);
            List<WebElement> optionsAfterCollapse = driver.findElements(optionsLocator);

            if (optionsAfterCollapse.isEmpty()) {
                System.out.println("Dropdown collapsed successfully after second click.");
                System.out.println("Test Passed – Dropdown expands and collapses properly.");
            } else {
                throw new Exception("Dropdown did not collapse properly on second click.");
            }

        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
            if (driver != null) {
                takeScreenshot(driver, "TS_HDR_02_ExpandCollapse_Failure");
            }
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Utility Method
    private static void takeScreenshot(ChromeDriver driver, String fileName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\BIBA_Automation_Project\\ErrorShots" + fileName + ".png");
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
