package TestCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;


public class BaseClass {
	
	
	
	
	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	@BeforeTest(groups= {"Sanity","Regression","Functional"})
	@Parameters({"os","browser"})
    public void Setup(@Optional("windows")String os,@Optional("chrome")String br) throws IOException 
    {
		  
		  FileReader file = new FileReader("./src//test//resources//Config.properties");
		  p=new Properties();
		  p.load(file);
		  
		  if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
			{
				DesiredCapabilities capabilities = new DesiredCapabilities();
				
				//OS
				if(os.equalsIgnoreCase("Windows")) 
				{
					capabilities.setPlatform(Platform.WIN10);
				}
				else if(os.equalsIgnoreCase("Mac"))
				{
					capabilities.setPlatform(Platform.MAC);
				}
				else if(os.equalsIgnoreCase("linux")) 
				{
					capabilities.setPlatform(Platform.LINUX);
				}
				else 
				{
					System.out.println("No Matching os");
					return;
				}
				
				
				//Browser
				switch(br.toLowerCase()) 
				{
				case "chrome": capabilities.setBrowserName("chrome");break;
				case "edge": capabilities.setBrowserName("MicrosoftEdge");break;
				case "firefox": capabilities.setBrowserName("firefox");break;
				default:System.out.println("No Maching browser");return;
				}
				
				driver = new RemoteWebDriver(new URL("http://172.23.240.1:4444/wd/hub"),capabilities);
			}
		  
		  if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
		
		
		  logger = LogManager.getLogger(this.getClass());
		  switch(br.toLowerCase()) 
		  {
		  case "chrome":driver = new ChromeDriver();break;
		  case "edge":driver = new EdgeDriver();break;
		  case "firefox":driver=new FirefoxDriver();break;
		  default :System.out.println("Invalid browser name....");return;
		  
		  }
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.manage().deleteAllCookies();
		  
		  driver.get(p.getProperty("appUrl"));
		  driver.manage().window().maximize();

	  }
    }
	@AfterTest
	public void teardown() {
		driver.quit();
	}
	public String captureScreen(String tname) throws IOException{
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilePath = System.getProperty("user.dir")+"\\ScreenShots\\"+ tname+"_"+timeStamp+".png";
		File TargetFile = new File(targetFilePath);
		sourceFile.renameTo(TargetFile);
		return targetFilePath;
		
		
	}

}
