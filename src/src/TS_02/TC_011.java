package src.TS_02;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TC_011 {

    // 📂 Centralized screenshot folder
    private static final String SCREENSHOT_PATH = "C:\\BIBA_Automation_Project\\ErrorShots";

    public static void main(String[] args) {
        ChromeDriver driver = null;

        try {
            // 🔧 Step 1: Setup ChromeDriver
            System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // 🌐 Step 2: Navigate to BIBA homepage
            driver.get("https://www.biba.in/");
            System.out.println("Navigated to https://www.biba.in/");

            // 🔍 Step 3: Locate the Country/Shipping dropdown
            By dropdownLocator = By.cssSelector("div.header-country-selector, div.ship-to-wrapper, .ship-to");
            WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
            System.out.println("Shipping/Country dropdown is visible in the header.");

            // ⬇ Step 4: Expand the dropdown
            dropdown.click();
            Thread.sleep(2000);
            System.out.println("Dropdown expanded successfully.");

            // 📜 Step 5: Verify country options
            By optionsLocator = By.cssSelector(".ship-to__dropdown li, .ship-to__dropdown a");
            var options = driver.findElements(optionsLocator);

            if (options.isEmpty()) {
                throw new Exception("No options found in the country/shipping dropdown.");
            }

            System.out.println("Found " + options.size() + " country options:");
            for (WebElement option : options) {
                System.out.println(" - " + option.getText());
            }

            // ✅ Step 6: Select first country option
            WebElement firstOption = options.get(0);
            String selectedCountry = firstOption.getText();
            firstOption.click();
            Thread.sleep(2000);
            System.out.println("Selected country: " + selectedCountry);

            // 🔁 Step 7: Refresh and verify persistence
            driver.navigate().refresh();
            Thread.sleep(3000);

            WebElement dropdownAfterRefresh = wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownLocator));
            String dropdownText = dropdownAfterRefresh.getText();

            if (dropdownText.contains(selectedCountry)) {
                System.out.println("Country selection persisted after refresh: " + dropdownText);
                System.out.println("Test Passed – Dropdown is visible, functional, and persistent.");
            } else {
                throw new Exception("Country selection did not persist after refresh.");
            }

        } catch (Exception e) {
            System.out.println("Exception caught: " + e.getMessage());
            if (driver != null) {
                takeScreenshot(driver, "CountryDropdown_Failure");
            } else {
                System.out.println("Screenshot skipped – browser not initialized.");
            }

        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            } else {
                System.out.println("Browser was never started, skipping quit().");
            }
        }
    }

    // 📸 Screenshot Utility with Timestamp
    private static void takeScreenshot(ChromeDriver driver, String fileName) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            File folder = new File(SCREENSHOT_PATH);
            if (!folder.exists()) folder.mkdirs();

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(folder, fileName + "_" + timestamp + ".png");
            Files.copy(src.toPath(), dest.toPath());

            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
