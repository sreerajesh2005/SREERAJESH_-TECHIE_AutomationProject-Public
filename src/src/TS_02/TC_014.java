package src.TS_02;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;

public class TC_014 {

    public static void main(String[] args) {
        ChromeDriver driver = null;

        try {
            // Step 1: Setup WebDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            // Step 2: Go to BIBA homepage
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to https://www.biba.in/");

            // Step 3: Locate the country/shipping dropdown
            By dropdownLocator = By.cssSelector("div.header-country-selector, div.ship-to-wrapper, .ship-to");
            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(dropdownLocator));
            System.out.println("Country dropdown is visible.");

            // Step 4: Click dropdown to expand
            dropdown.click();
            Thread.sleep(2000);
            System.out.println("Dropdown expanded successfully.");

            // Step 5: Locate and select a specific country (e.g., UAE or USA)
            By optionsLocator = By.cssSelector(".ship-to__dropdown li, .ship-to__dropdown a");
            List<WebElement> options = driver.findElements(optionsLocator);

            if (options.isEmpty()) {
                throw new Exception("No country options found in dropdown.");
            }

            WebElement targetCountry = null;
            for (WebElement option : options) {
                String text = option.getText().trim();
                if (text.equalsIgnoreCase("UAE") || text.equalsIgnoreCase("USA")) {
                    targetCountry = option;
                    break;
                }
            }

            if (targetCountry == null) {
                throw new Exception("Expected country (USA or UAE) not found in dropdown.");
            }

            String selectedCountry = targetCountry.getText().trim();
            targetCountry.click();
            System.out.println("Selected country: " + selectedCountry);

            // Step 6: Wait for page refresh or content update
            Thread.sleep(5000);

            // Step 7: Re-locate dropdown after refresh to verify persistence
            WebElement dropdownAfterRefresh = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
            String dropdownText = dropdownAfterRefresh.getText();

            System.out.println("After refresh, dropdown shows: " + dropdownText);

            // Step 8: Validate if selected country persists and content updated
            if (dropdownText.contains(selectedCountry)) {
                System.out.println("Country selection persisted: " + dropdownText);
            } else {
                throw new Exception("Country selection not persisted after refresh.");
            }

            // Optional: Check for currency or localized indicator (for verification)
            String pageSource = driver.getPageSource().toLowerCase();
            if (pageSource.contains("aed") || pageSource.contains("usd")) {
                System.out.println("Currency updated for " + selectedCountry + ".");
                System.out.println("Test Passed – Country selection and preference updated successfully.");
            } else {
                System.out.println("Currency not visibly updated but country persisted – partial pass.");
            }

        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
            if (driver != null) {
                takeScreenshot(driver, "TS_HDR_02_CountrySelection_Failure");
            }
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Screenshot Utility
    private static void takeScreenshot(ChromeDriver driver, String fileName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File("C:\\BIBA_Automation_Project\\ErrorShots" + fileName + ".png");
            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());
            System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
