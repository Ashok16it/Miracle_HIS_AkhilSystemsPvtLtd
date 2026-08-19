package Utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
	
    private static ExtentReports extent;

    public static ExtentReports setupReport() {
    	
        if (extent == null) {

            String path = System.getProperty("user.dir")
                    + "/reports/ExtentReportsDemoProject.html";

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(path);

            spark.config().setReportName("Automation Report");
            spark.config().setDocumentTitle("Test Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Ashok");
        }

        return extent;
    }
}