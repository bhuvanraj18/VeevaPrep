package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {

            Path reportPath = Path.of("reports", "LoginReport.html");
            try {
                Files.createDirectories(reportPath.getParent());
                Files.deleteIfExists(reportPath);
            } catch (IOException e) {
                throw new UncheckedIOException("Failed to prepare automation report: " + reportPath, e);
            }

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath.toString());

            spark.config().setDocumentTitle("Automation Test Report");
            spark.config().setReportName("AutomationExercise Login Testing");
            spark.config().setTheme(Theme.DARK);
            spark.config().setEncoding("UTF-8");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "AutomationExercise");
            extent.setSystemInfo("Module", "Login");
            extent.setSystemInfo("Framework", "Selenium TestNG");
            extent.setSystemInfo("Language", "Java");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
        }

        return extent;
    }
}