package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import factory.DriverFactory;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter("test-output/ExtentReports/ExtentReport.html");
            reporter.config().setDocumentTitle("Automation Report");
            reporter.config().setReportName("Selenium Cucumber TestNG");
            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }

    public static void createTest(String name) {
        ExtentTest t = getInstance().createTest(name);
        test.set(t);
    }

    public static void info(String msg) {
        test.get().info(msg);
        getInstance().flush();
    }

    public static void pass(String msg) {
        test.get().pass(msg);
        getInstance().flush();
    }

    public static void fail(String msg) {
        test.get().fail(msg);
        try {
            String path = captureScreenshot(DriverFactory.getDriver());
            test.get().addScreenCaptureFromPath(path);
        } catch (IOException e) {
            e.printStackTrace();
        }
        getInstance().flush();
    }

    private static String captureScreenshot(WebDriver driver) throws IOException {
        String ts = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File("test-output/ExtentReports/screenshots/screenshot_" + ts + ".png");
        Files.createDirectories(dest.getParentFile().toPath());
        Files.copy(src.toPath(), dest.toPath());
        return dest.getPath();
    }
}
