package testComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import io.cucumber.core.internal.com.fasterxml.jackson.core.type.TypeReference;
import io.cucumber.core.internal.com.fasterxml.jackson.databind.ObjectMapper;
import pageObjects.PajeObjectManager;

public class TestBase {
	
public WebDriver driver;
public PajeObjectManager pageObjectManager;
	
	
	
	public WebDriver webDriverManger() throws IOException {
		
		if(driver==null)
		{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\global.properties");
		prop.load(fis);
		
		
		
		String browser=System.getProperty("browser")!=null?System.getProperty("browser"):prop.getProperty("browser");
		String url=prop.getProperty("URL");
		
		
		if (browser.equalsIgnoreCase("chrome")) 
			
		
		{	ChromeOptions options=new ChromeOptions();
		options.setAcceptInsecureCerts(true);
			System.getProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\src\\test\\resources\\chromedriver.exe");
		  driver=new ChromeDriver(options);
		
		}
		else if(browser.equalsIgnoreCase("firefox"))
		{
			System.getProperty("webdriver.gecko.driver", System.getProperty("user.dir")+"\\src\\test\\resources\\geckodriver.exe");
			  driver=new FirefoxDriver();
			
		}
		else if (browser.equalsIgnoreCase("edge"))
			
		{
			
			System.getProperty("webdriver.edge.driver", System.getProperty("user.dir")+"\\src\\test\\resources\\msedgedriver.exe");
			  driver=new EdgeDriver();
		}
		else
		{
			System.getProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\src\\test\\resources\\chromedriver.exe");
			  driver=new ChromeDriver();
		
		}
		
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		}
		return driver;}
	

	@BeforeMethod
	public void Initializdriver() throws IOException
	{
		TestBase testBase=new TestBase();
		driver=testBase.webDriverManger();
		 pageObjectManager=new PajeObjectManager(driver);
	 
	
		
	}
	public List<HashMap<String,String>> getDataToMap(String filePath) throws IOException
	{
	
	//Convert json to String
	File file=new File(filePath);
	String jsonContent = FileUtils.readFileToString(file , StandardCharsets.UTF_8);

	//convert String to HashMap using mapper clss
	ObjectMapper mapper= new ObjectMapper();
	List<HashMap<String, String>> data = mapper.readValue(
            jsonContent,
            new TypeReference<List<HashMap<String, String>>>() {}
        );
	
	return data;

}
	@AfterMethod
	public void tearDown() throws IOException
	{
		driver.close();
	}
	
public String getScreenshot(String testCaseName,WebDriver driver) throws IOException
{
	TakesScreenshot ts=((TakesScreenshot)driver);
	File source=ts.getScreenshotAs(OutputType.FILE);
	String path=System.getProperty("user.dir")+"//reports//"+testCaseName+".png";
	File destination=new File(path);
	FileUtils.copyFile(source, destination);
	return path;
}





}
