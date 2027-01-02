package testComponents;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportsNG {
	
	
	public static ExtentReports getReportObject() 	{
		String path=System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter reporter=new ExtentSparkReporter(path);
		reporter.config().setReportName("FirstReport");
		reporter.config().setDocumentTitle("Automation test");
		
		
		ExtentReports extent=new ExtentReports();
		extent.attachReporter(reporter);
		return extent;
		
	}

}
