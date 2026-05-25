package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReportObject() {
        if (extent == null) {
            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/InternetBotReport.html");

            reporter.config().setReportName("InternetBot Automation Report");
            reporter.config().setDocumentTitle("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Tester", "Ragavi");
            extent.setSystemInfo("Project", "InternetBot Selenium Framework");
        }

        return extent;
    }
}