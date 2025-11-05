package src.TS_01;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TC_001 {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver","C:\\SeleniumPratice\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            // Step 1: Open Browser and Navigate to URL
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driver.get("https://www.biba.in/");

            // Step 2: Locate the logo element
            WebElement logo = driver.findElement(By.xpath("//img[@alt='Biba']"));

            // Step 3: Verify if the logo is displayed
            if (logo.isDisplayed()) {
                System.out.println("Test Passed: BIBA logo is visible on the homepage.");
            } else {
                System.out.println("Test Failed: BIBA logo is not visible on the homepage.");
                takeScreenshot(driver, "BibaLogoNotVisible");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            takeScreenshot(driver, "BibaLogoTestException");

        } finally {
            // Step 4: Close Browser
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }

    // Screenshot Method with Timestamp (No FileUtils required)
    public static void takeScreenshot(WebDriver driver, String baseFileName) {
        try {
            // Create folder if not exists
            File folder = new File("C:\\BIBA_Automation_Project\\ErrorShots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Generate timestamp
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String fileName = baseFileName + "_" + timestamp + ".png";

            // Take and save screenshot
            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(folder, fileName);
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println(" Screenshot saved as: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Unable to save screenshot: " + e.getMessage());
        }
    }
}
