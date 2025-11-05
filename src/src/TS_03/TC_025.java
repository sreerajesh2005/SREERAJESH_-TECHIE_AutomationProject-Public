package src.TS_03;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TC_025 {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // ✅ Setup ChromeDriver Path
        	  System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");

            driver = new ChromeDriver();
            driver.manage().window().maximize();

            // ✅ Step 1: Navigate to BIBA site
            driver.get("https://www.biba.in/");
            Thread.sleep(4000);

            // ✅ Step 2: Locate and verify search bar
            WebElement searchBar = driver.findElement(By.cssSelector("input[name='q']"));
            if (!searchBar.isDisplayed()) {
                throw new Exception("Search bar not visible on the header.");
            }
            System.out.println("Search bar is visible on header.");

            // ✅ Step 3: Leave search bar blank
            searchBar.clear();
            Thread.sleep(1000);

            // ✅ Step 4: Click on search icon to trigger search
            WebElement searchIcon = driver.findElement(By.cssSelector("button.search-icon, button[type='submit']"));
            searchIcon.click();
            Thread.sleep(4000);

            // ✅ Step 5: Validate site response
            String pageSource = driver.getPageSource().toLowerCase();
            if (pageSource.contains("sorry! we could not find any products")) {
                System.out.println("Test Passed: Blank search triggered and site displayed 'SORRY! We could not find any products…' message.");
            } else {
                System.out.println("Test Failed: Unexpected behavior when search triggered with no input.");
                captureScreenshot(driver, "TS_HDR_03_BlankSearch_Failure");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            captureScreenshot(driver, "TS_HDR_03_BlankSearch_Exception");

        } finally {
            // ✅ Always close the browser
            if (driver != null) {
                driver.quit();
                System.out.println("Browser closed successfully.");
            }
        }
    }

    // 📸 Reusable Screenshot Capture Method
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
