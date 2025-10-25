package A1.TestComponents;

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
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import A1.PageObjectModel.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Basetest {
	public WebDriver driver;
	//public LandingPage landingPage;
	public WebDriver InitializeDriver() throws IOException
	{
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"/src/main/java/A1/Resources/GlobalData.properties");
		prop.load(fis);
		String BrowserName=prop.getProperty("browser");
		if(BrowserName.equalsIgnoreCase("chrome"))
		{
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			
		}
		else if(BrowserName.equalsIgnoreCase("firefox"))
		{
			
		}
		else if(BrowserName.equalsIgnoreCase("edge"))
		{
			
		};
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;      
	}

	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath),
				StandardCharsets.UTF_8);
		//sting to hashmap using jackson databinding
		ObjectMapper mapper= new ObjectMapper();
		
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		//{map}{map1}
		return data;
	}
	
	public String getScreenshot(String testCaseName, WebDriver driver2) throws IOException
	{
		
		//String jsonContent=FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File Source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"/reports/"+testCaseName+".png");
		FileUtils.copyFile(Source, file);
		return System.getProperty("user.dir")+"/reports/"+testCaseName+".png";
		
	}
	/*public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
	    if (driver == null) {
	        System.out.println("Driver is null, cannot capture screenshot.");
	        return null;
	    }

	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);
	    if (source == null) {
	        System.out.println("Failed to capture screenshot as file.");
	        return null;
	    }
	    
	    String filePath = System.getProperty("user.dir") + "/reports/" + testCaseName + ".png";
	    File destination = new File(filePath);
	    
	    try {
	        FileUtils.copyFile(source, destination);
	        System.out.println("Screenshot taken and saved to: " + filePath);
	    } catch (IOException e) {
	        System.out.println("Failed to copy screenshot file to destination: " + e.getMessage());
	        throw e;
	    }
	    
	    return filePath;
	}*/
	
	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException
	{
		driver=InitializeDriver();
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
		
	}
	
	@AfterMethod (alwaysRun = true)
	public void teardown()
	{
		driver.close();
	}
}
