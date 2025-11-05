package src.TS_02;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;

public class TC_015 {

    public static void main(String[] args) {
        ChromeDriver driver = null;

        try {
            // Step 1: Setup WebDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 2: Navigate to BIBA homepage
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to https://www.biba.in/");

            // Step 3: Locate the Country/Shipping dropdown
            By dropdownLocator = By.cssSelector("div.header-country-selector, div.ship-to-wrapper, .ship-to");
            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
            System.out.println("Shipping dropdown is visible on header.");

            // Step 4: Click dropdown to expand options
            dropdown.click();
            Thread.sleep(2000);
            System.out.println("Dropdown expanded successfully.");

            // Step 5: Find and select “India” from the list
            By optionsLocator = By.cssSelector(".ship-to__dropdown li, .ship-to__dropdown a");
            List<WebElement> countryOptions = driver.findElements(optionsLocator);

            if (countryOptions.isEmpty()) {
                throw new Exception(" No country options found in dropdown.");
            }

            WebElement indiaOption = null;
            for (WebElement option : countryOptions) {
                String text = option.getText().trim();
                if (text.equalsIgnoreCase("India")) {
                    indiaOption = option;
                    break;
                }
            }

            if (indiaOption == null) {
                throw new Exception("India option not found in dropdown.");
            }

            indiaOption.click();
            System.out.println("Selected country: India");

            // Step 6: Wait for page refresh or change
            Thread.sleep(5000);

            // Step 7: Reload the page manually to check persistence
            driver.navigate().refresh();
            System.out.println("Page refreshed.");

            // Step 8: Locate dropdown again and check selected country text
            WebElement dropdownAfterRefresh = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
            String dropdownText = dropdownAfterRefresh.getText();
            System.out.println("Dropdown text after reload: " + dropdownText);

            // Step 9: Validate that selection persisted
            if (dropdownText.toLowerCase().contains("india")) {
                System.out.println("PASS: Selected country 'India' persisted correctly after reload.");
            } else {
                throw new Exception("FAIL: Selected country did not persist after reload.");
            }

            System.out.println("Test Passed – Country persistence verified successfully.");

        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());

            // Capture screenshot on failure
            if (driver != null) {
                takeScreenshot(driver, "TS_HDR_02_CountryPersistence_Failure");
            } else {
                System.out.println("Screenshot skipped – Browser not initialized.");
            }

        } finally {
            // Step 10: Close browser always
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            } else {
                System.out.println("Browser was never started, skipping quit().");
            }
        }
    }

    // 📸 Screenshot utility
    private static void takeScreenshot(ChromeDriver driver, String fileName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\BIBA_Automation_Project\\ErrorShots" + fileName + ".png");
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }
}
