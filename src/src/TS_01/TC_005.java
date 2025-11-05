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

public class TC_005 {

    private static final String REPORT_PATH = "C:\\AutomationProject\\Reports\\LogoAlignmentReport.txt";
    private static final String SCREENSHOT_PATH = "C:\\BIBA_Automation_Project\\ErrorShots";

    public static void main(String[] args) throws IOException, InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\SeleniumPratice\\Driver\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        File reportFolder = new File("C:\\AutomationProject\\Reports");
        if (!reportFolder.exists()) reportFolder.mkdirs();

        try (FileWriter report = new FileWriter(REPORT_PATH, true)) {

            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
            report.write("\n==============================\n");
            report.write("Logo Alignment Test Started at: " + timestamp + "\n");

            driver.get("https://www.biba.in/");
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            // Locate header and logo
            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("header")));
            WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//img[contains(@alt,'Biba') or contains(@src,'biba-logo')]")));

            // ✅ Step 1: Horizontal Alignment Check
            Point logoLocation = logo.getLocation();
            Dimension logoSize = logo.getSize();
            Dimension headerSize = header.getSize();

            int logoLeft = logoLocation.getX();
            int logoTop = logoLocation.getY();
            int logoCenterY = logoTop + (logoSize.getHeight() / 2);
            int headerCenterY = headerSize.getHeight() / 2;

            boolean isLeftAligned = logoLeft < 200; // heuristic: left side of header
            boolean isVerticallyCentered = Math.abs(headerCenterY - logoCenterY) < 10;

            // ✅ Step 2: Overlap Check
            boolean overlapDetected = false;
            try {
                WebElement navMenu = driver.findElement(By.xpath("//nav"));
                Rectangle logoRect = logo.getRect();
                Rectangle navRect = navMenu.getRect();

                // Check for overlap in X/Y coordinates
                if (logoRect.x + logoRect.width > navRect.x && logoRect.y < navRect.y + navRect.height) {
                    overlapDetected = true;
                }
            } catch (NoSuchElementException ignored) {
                report.write(" Navigation menu not found. Skipping overlap check.\n");
            }

            // ✅ Step 3: Write results
            if (isLeftAligned && isVerticallyCentered && !overlapDetected) {
                System.out.println(" Logo properly aligned in header area.");
                report.write(" PASS - Logo is correctly left-aligned and vertically centered, with no overlap.\n");
            } else {
                System.out.println("Logo misaligned or overlapping detected.");
                report.write(" FAIL - Logo alignment issue detected.\n");
                report.write("   Left aligned: " + isLeftAligned + "\n");
                report.write("   Vertically centered: " + isVerticallyCentered + "\n");
                report.write("   Overlap with nav: " + overlapDetected + "\n");
                takeScreenshot(driver, "LogoAlignmentFail", report);
            }

            report.write("Test completed.\n");
            report.write("==============================\n\n");

        } catch (Exception e) {
            System.out.println("Exception occurred: " + e.getMessage());
        } finally {
            driver.quit();
            System.out.println("Browser closed successfully.");
        }
    }

    // ✅ Screenshot helper
    public static void takeScreenshot(WebDriver driver, String fileName, FileWriter report) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            File folder = new File(SCREENSHOT_PATH);
            if (!folder.exists()) folder.mkdirs();

            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File dest = new File(folder, fileName + "_" + timestamp + ".png");
            FileHandler.copy(src, dest);

            String path = dest.getAbsolutePath();
            System.out.println("Screenshot saved: " + path);
            report.write("Screenshot saved: " + path + "\n");
        } catch (IOException e) {
            System.out.println("Screenshot save failed: " + e.getMessage());
        }
    }
}
