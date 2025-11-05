package src.TS_01;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_002 {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver","C:\\SeleniumPratice\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            // Step 1: Open Browser and Navigate to URL
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.get("https://www.biba.in/");

            // Step 2: Wait until the logo is visible
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@alt='Biba']")));

            System.out.println("Step 1: BIBA logo is visible on initial load.");

            JavascriptExecutor js = (JavascriptExecutor) driver;

            // Step 3: Scroll down the page
            js.executeScript("window.scrollBy(0, 1200);");
            Thread.sleep(2500);

            // Step 4: Check if logo is still visible or hidden during scroll
            if (logo.isDisplayed()) {
                System.out.println("Step 2: Logo remained visible during scroll down.");
            } else {
                System.out.println("Step 2: Logo not visible after scroll down — may hide in sticky header, checking scroll up...");
            }

            // Step 5: Scroll back to top
            js.executeScript("window.scrollTo(0, 0);");
            Thread.sleep(2500);

            // Step 6: Wait for logo to reappear
            boolean visibleAfterScrollUp = wait.until(ExpectedConditions.visibilityOf(logo)).isDisplayed();
            if (visibleAfterScrollUp) {
                System.out.println("Step 3: Logo reappeared correctly after scrolling back to top.");
            } else {
                System.out.println("Step 3 Failed: Logo did not reappear after scrolling up.");
                takeScreenshot(driver, "LogoNotVisible_AfterScroll");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            takeScreenshot(driver, "LogoScrollTest_Exception");

        } finally {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }

    // Screenshot Method with Timestamp
    public static void takeScreenshot(WebDriver driver, String baseFileName) {
        try {
            File folder = new File("C:\\BIBA_Automation_Project\\ErrorShots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String fileName = baseFileName + "_" + timestamp + ".png";

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destFile = new File(folder, fileName);
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);

            System.out.println("Screenshot saved as: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Unable to save screenshot: " + e.getMessage());
        }
    }
}
