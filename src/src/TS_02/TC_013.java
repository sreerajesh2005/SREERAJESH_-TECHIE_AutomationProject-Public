package src.TS_02;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.*;

public class TC_013 {

    public static void main(String[] args) {
        ChromeDriver driver = null;

        try {
            // Step 1: Setup WebDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 2: Launch BIBA homepage
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to https://www.biba.in/");

            // Step 3: Locate and expand the shipping dropdown
            By dropdownLocator = By.cssSelector("div.header-country-selector, div.ship-to-wrapper, .ship-to");
            WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
            dropdown.click();
            Thread.sleep(2000);
            System.out.println("Dropdown expanded successfully.");

            // Step 4: Capture all country options
            By optionsLocator = By.cssSelector(".ship-to__dropdown li, .ship-to__dropdown a");
            List<WebElement> options = driver.findElements(optionsLocator);

            if (options.isEmpty()) {
                throw new Exception("No countries found in the dropdown list.");
            }

            // Step 5: Extract text from each option and check validity
            Set<String> countrySet = new HashSet<>();
            List<String> duplicates = new ArrayList<>();
            boolean hasBlank = false;

            for (WebElement option : options) {
                String country = option.getText().trim();
                if (country.isEmpty()) {
                    hasBlank = true;
                } else if (!countrySet.add(country)) {
                    duplicates.add(country);
                }
                System.out.println("Found: " + country);
            }

            // Step 6: Validate expected countries
            List<String> expectedCountries = Arrays.asList("India", "UAE", "USA");
            boolean expectedPresent = countrySet.stream().anyMatch(expectedCountries::contains);

            // Step 7: Evaluate validation results
            if (hasBlank) {
                throw new Exception("Blank country values found in dropdown.");
            } else if (!duplicates.isEmpty()) {
                throw new Exception("Duplicate country entries found: " + duplicates);
            } else if (!expectedPresent) {
                throw new Exception("Expected countries (India/UAE/USA) not found in dropdown.");
            } else {
                System.out.println("Dropdown contains valid, non-repetitive country options: " + countrySet);
                System.out.println("Test Passed – Country list verified successfully.");
            }

        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
            if (driver != null) {
                takeScreenshot(driver, "TS_HDR_02_CountryListValidation_Failure");
            }
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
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
            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
