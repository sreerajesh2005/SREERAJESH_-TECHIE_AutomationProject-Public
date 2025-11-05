package src.TS_01;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TC_004 {

    private static final String REPORT_PATH = "C:\\AutomationProject\\Reports\\ZoomTestReport.txt";
    private static final String SCREENSHOT_PATH = "C:\\AutomationProject\\ErrorShots\\";

    public static void main(String[] args) throws IOException, InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        File reportFolder = new File("C:\\AutomationProject\\Reports");
        if (!reportFolder.exists()) reportFolder.mkdirs();

        try (FileWriter report = new FileWriter(REPORT_PATH, true)) {

            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            report.write("\n==============================\n");
            report.write("Zoom Logo Visibility Test Started at: " + timestamp + "\n");

            driver.get("https://www.biba.in/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            WebElement logo = null;
            try {
                logo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//img[contains(@alt,'Biba') or contains(@src,'biba-logo')]")));
                System.out.println("Logo found successfully!");
                report.write("Logo found successfully on homepage.\n");
            } catch (TimeoutException e) {
                System.out.println("Logo not found even after waiting!");
                report.write("Logo not found on homepage!\n");
                takeScreenshot(driver, "Logo_NotFound", report);
                driver.quit();
                return;
            }

            // ✅ Zoom levels check
            int[] zoomLevels = {75, 100, 125, 150};

            for (int zoom : zoomLevels) {
                ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='" + zoom + "%'");
                Thread.sleep(2000);

                try {
                    if (logo.isDisplayed()) {
                        System.out.println("Logo visible at " + zoom + "% zoom.");
                        report.write("PASS - Logo visible at " + zoom + "% zoom.\n");
                    } else {
                        System.out.println("Logo NOT visible at " + zoom + "% zoom.");
                        report.write("FAIL - Logo not visible at " + zoom + "% zoom.\n");
                        takeScreenshot(driver, "LogoZoomFail_" + zoom, report);
                    }
                } catch (StaleElementReferenceException e) {
                    // Refetch if detached
                    try {
                        logo = driver.findElement(By.xpath("//img[contains(@alt,'Biba') or contains(@src,'biba-logo')]"));
                        if (logo.isDisplayed()) {
                            System.out.println("Logo re-found and visible at " + zoom + "% zoom.");
                            report.write("PASS - Logo re-found and visible at " + zoom + "% zoom.\n");
                        } else {
                            System.out.println(" Logo not visible after refetch at " + zoom + "% zoom.");
                            report.write("FAIL - Logo not visible after refetch at " + zoom + "% zoom.\n");
                            takeScreenshot(driver, "LogoZoomRefetchFail_" + zoom, report);
                        }
                    } catch (Exception innerEx) {
                        System.out.println("Logo could not be re-found at " + zoom + "% zoom.");
                        report.write("FAIL - Logo could not be re-found at " + zoom + "% zoom.\n");
                        takeScreenshot(driver, "LogoZoomRefetchFail_" + zoom, report);
                    }
                }
            }

            report.write("Test completed successfully.\n");
            report.write("==============================\n\n");

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }

    // ✅ Screenshot helper (logs path in report)
    public static void takeScreenshot(WebDriver driver, String fileName, FileWriter report) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            File folder = new File("C:\\BIBA_Automation_Project\\ErrorShots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(folder, fileName + "_" + timestamp + ".png");
            FileHandler.copy(src, dest);

            String screenshotPath = dest.getAbsolutePath();
            System.out.println(" Screenshot saved: " + screenshotPath);
            report.write("Screenshot saved: " + screenshotPath + "\n");

        } catch (IOException e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
            try {
                report.write("Screenshot failed: " + e.getMessage() + "\n");
            } catch (IOException ignored) {}
        }
    }
}
