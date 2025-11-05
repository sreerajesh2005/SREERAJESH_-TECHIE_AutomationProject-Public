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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TC_003 {

    public static void main(String[] args) {

        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();

        try {
            // Step 1: Open Homepage
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            driver.get("https://www.biba.in/");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Step 2: Navigate to Kurtas page
            WebElement kurtasLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href, '/kurtas')]")));
            kurtasLink.click();
            System.out.println("Navigated to Kurtas page.");
            Thread.sleep(3000);

            String kurtasURL = driver.getCurrentUrl();
            System.out.println("Current URL (Kurtas): " + kurtasURL);

            // Step 3: Click the BIBA logo
            WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//img[@alt='Biba']")));
            logo.click();
            System.out.println("Logo clicked — checking redirection...");

            // Step 4: Wait and verify redirection
            wait.until(ExpectedConditions.urlContains("biba.in"));
            String currentURL = driver.getCurrentUrl();

            System.out.println("Current URL after click: " + currentURL);

            if (currentURL.contains("biba.in")) {
                System.out.println("Test Passed: Clicking logo redirected to homepage successfully.");
            } else {
                System.out.println("Test Failed: Not redirected to homepage correctly.");
                takeScreenshot(driver, "LogoRedirectFailed");
            }

        } catch (Exception e) {
            System.out.println("Exception Occurred: " + e.getMessage());
            takeScreenshot(driver, "LogoRedirect_Exception");

        } finally {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }

    // Screenshot Method (called only when failure or exception)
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

            System.out.println("Screenshot captured for failure: " + destFile.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Unable to save screenshot: " + e.getMessage());
        }
    }
}
