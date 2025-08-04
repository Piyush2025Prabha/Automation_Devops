package E2E;

import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Util {
	
	public static WebDriver driver;
	static ExtentReports Report;	
	
	public static void LaunchBrowser() {
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.demoblaze.com/");
				
	}
	
	public static void QuitBrowser() {
		
		driver.quit();
	}
	
	public static String captureScreenshot(String StepName){
		
		Date date = new Date();
		String FileName = StepName + date.toString().replace(":", "_").replace(" ", "_");
		String NewFileName = FileName + ".jpeg";
		String FullPath = "H:\\Star Agile\\Training\\CapstoneProjects\\E-commerce\\Screenshots\\" + NewFileName;
		
		
		try {
			Thread.sleep(1000);
			File Source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(Source, new File(FullPath));
			return FullPath;
		} catch (IOException e) {
			System.out.println(e.getStackTrace());
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
			
	}
	
	public static ExtentReports ExtentReport() {
		
		ExtentSparkReporter htmlReport = new ExtentSparkReporter("H:\\Star Agile\\Training\\CapstoneProjects\\E-commerce\\Extent Reports\\DemoBlazeReport.html");
		Report = new ExtentReports();
		Report.attachReporter(htmlReport);
		
		
		Report.setSystemInfo("Project Name", "Maven Demo Blaze Project");
		
		htmlReport.config().setDocumentTitle("Demo Blaze Project");	
		htmlReport.config().setReportName("E2E Automation");
		htmlReport.config().setTheme(Theme.STANDARD);
		htmlReport.config().setTimeStampFormat("MM-DD-YYYY");
		
		
		return Report;
		
	}

}
