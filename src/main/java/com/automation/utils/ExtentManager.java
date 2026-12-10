package com.automation.utils;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {
    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            try {
                Path reportPath = Paths.get("target/reports/ExtentReport.html");
                Files.createDirectories(reportPath.getParent());

                ExtentSparkReporter spark = new ExtentSparkReporter(reportPath.toFile());
                spark.config().setTheme(Theme.DARK);
                spark.config().setDocumentTitle("Playwright Java Automation Report");
                spark.config().setReportName("Playwright E2E Regression");

                extent = new ExtentReports();
                extent.attachReporter(spark);
                extent.setSystemInfo("Framework", "Playwright Java + TestNG");
                extent.setSystemInfo("Environment", ConfigReader.get("env").toUpperCase());
                extent.setSystemInfo("Browser", ConfigReader.get("browser"));
            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize ExtentReports", e);
            }
        }
        return extent;
    }
}
