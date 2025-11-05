package src.TS_03;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_021 {

    // set your chromedriver.exe path here
    private static final String CHROME_DRIVER_PATH = "C:\\SeleniumPratice\\Driver\\chromedriver.exe";
    private static final String SCREENSHOT_DIR = "C:\\BIBA_Automation_Project\\ErrorShots";

    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // 1) Ensure chromedriver exists at path
            File driverFile = new File(CHROME_DRIVER_PATH);
            if (!driverFile.exists()) {
                throw new RuntimeException("chromedriver.exe not found at: " + CHROME_DRIVER_PATH
                        + "\nDownload matching ChromeDriver for your Chrome version and place it there.");
            }

            // 2) Setup driver and browser
            System.setProperty("webdriver.chrome.driver", CHROME_DRIVER_PATH);
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // 3) Open site
            driver.get("https://www.biba.in/");

            // 4) search terms to test
            String[] searchItems = { "kurtas", "shirts", "dupattas" };

            for (String item : searchItems) {
                try {
                    System.out.println("---- Running search for: " + item + " ----");

                    // Click the search icon to reveal the input (some pages hide it)
                    WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[contains(@aria-label,'Search') or contains(@class,'search-icon')]")));
                    searchIcon.click();

                    // Wait for the actual input (from the HTML you provided)
                    WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                            By.xpath("//input[contains(@class,'form-control') and contains(@class,'search-field')]")));

                    // Clear any pre-filled value, type search term, and submit
                    searchInput.clear();
                    searchInput.sendKeys(item);
                    // small pause before submitting to ensure JS picks up typing
                    Thread.sleep(400);
                    searchInput.sendKeys(Keys.ENTER);

                    // Wait for results to appear — validate by presence of keyword or product grid
                    // (adjust the result locator if site uses different structure)
                    boolean resultsFound = false;
                    try {
                        wait.until(ExpectedConditions.or(
                            ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), '" + item.toLowerCase() + "')]")),
                            ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector(".product-grid, .product-list, .plp-list"))
                        ));
                        // if waits pass, consider results found — verify number of hits
                        resultsFound = driver.findElements(By.xpath("//*[contains(translate(text(),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'), '" + item.toLowerCase() + "')]")).size() > 0
                                || driver.findElements(By.cssSelector(".product-grid .product, .product-list .product, .plp-list .product")).size() > 0;
                    } catch (Exception ignored) {
                        resultsFound = false;
                    }

                    if (resultsFound) {
                        System.out.println("Search PASS for '" + item + "': results displayed.");
                    } else {
                        throw new Exception("No results found or result page didn't load properly for '" + item + "'.");
                    }

                    // Navigate back to homepage to prepare next iteration (or re-open site)
                    driver.navigate().to("https://www.biba.in/");
                    wait.until(ExpectedConditions.titleContains("Biba")); // small guard

                } catch (Exception singleTestEx) {
                    System.out.println("Search FAILED for: " + item + " -> " + singleTestEx.getMessage());
                    saveScreenshot(driver, "Search_" + item + "_Failure");
                    // continue to next search term
                }
            }

            System.out.println("---- All searches completed ----");

        } catch (Exception e) {
            System.out.println("Test suite exception: " + e.getMessage());
            saveScreenshot(driver, "TC_021_Suite_Exception");
        } finally {
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            } else {
                System.out.println("Browser was not initialized; nothing to quit.");
            }
        }
    }

    // helper: save screenshot with timestamp and safe null-check
    private static void saveScreenshot(WebDriver driver, String baseName) {
        try {
            if (driver == null) {
                System.out.println("Screenshot skipped (driver is null).");
                return;
            }
            // ensure folder exists
            File dir = new File(SCREENSHOT_DIR);
            if (!dir.exists()) dir.mkdirs();

            String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String filename = baseName + "_" + ts + ".png";
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(dir, filename);
            FileHandler.copy(src, dest);
            System.out.println("Screenshot saved: " + dest.getAbsolutePath());
        } catch (IOException ioe) {
            System.out.println("Failed saving screenshot: " + ioe.getMessage());
        } catch (WebDriverException wde) {
            System.out.println("Failed to capture screenshot (WebDriverException): " + wde.getMessage());
        }
    }
}
