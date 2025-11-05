package src.TS_03;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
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

public class TC_024 {
    public static void main(String[] args) {
        WebDriver driver = null;

        try {
            // ✅ Setup ChromeDriver Path
            System.setProperty("webdriver.chrome.driver", "C:\\\\SeleniumPratice\\\\Driver\\\\chromedriver.exe");
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            // ✅ Step 1: Go to URL
            driver.get("https://www.biba.in/");
            Thread.sleep(4000);

            // ✅ Step 2: Verify search bar is visible
            WebElement searchBar = driver.findElement(By.cssSelector("input[name='q']"));
            if (searchBar.isDisplayed()) {
                System.out.println("Search bar is visible on header.");
            } else {
                throw new Exception("Search bar not visible.");
            }

            // ✅ Step 3: Verify placeholder text
            String placeholder = searchBar.getAttribute("placeholder");
            System.out.println("Placeholder text: " + placeholder);
            if (placeholder == null || placeholder.isEmpty()) {
                throw new Exception("Placeholder text is missing.");
            }

            // ✅ Step 4: Enter valid search data
            String validSearch = "Co-ord Sets";
            searchBar.sendKeys(validSearch);
            Thread.sleep(2000);

            // ✅ Step 5: Press Enter key
            searchBar.sendKeys(Keys.ENTER);
            Thread.sleep(4000);

            // ✅ Step 6: Verify result page loaded correctly
            String title = driver.getTitle().toLowerCase();
            if (title.contains("co-ord")) {
                System.out.println("Enter key triggered search successfully and redirected to results page.");
            } else {
                throw new Exception("Search results page did not load as expected.");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            captureScreenshot(driver, "TS_HDR_03_SearchFailure");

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
                dest.getParentFile().mkdirs(); // create folder if not exists
                FileHandler.copy(src, dest);
                System.out.println("Screenshot saved at: " + dest.getAbsolutePath());
            }
        } catch (IOException ex) {
            System.out.println("Unable to capture screenshot: " + ex.getMessage());
        }
    }
}
