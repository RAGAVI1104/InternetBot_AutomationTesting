package utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static String takeScreenshot(WebDriver driver, String testName) {
        String screenshotPath = "";

        try {
            File folder = new File("screenshots");
            if (!folder.exists()) {
                folder.mkdir();
            }

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            screenshotPath = "screenshots/" + testName + "_" + timestamp + ".png";

            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            File destination = new File(screenshotPath);

            Files.copy(source.toPath(), destination.toPath());

        } catch (Exception e) {
            System.out.println("Screenshot capture failed: " + e.getMessage());
        }

        return screenshotPath;
    }
}