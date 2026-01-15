package TestCases;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TC002_VerifyWithToggle extends BaseClass {
	

	@Test(groups= {"Regression","Functional"})
	public void VerifyWithToggle() {
		logger.info("****Starting TC002_VerifyWirhToggle*****");
		
		try {
		logger.info("****Logging in thorough Toggle Button*****");
		
		driver.findElement(By.xpath("//i[@class='fa fa-bars']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Login']")).click();
		driver.findElement(By.xpath("//input[@id='txt-username']")).sendKeys("John Doe");
	    driver.findElement(By.xpath("//input[@id='txt-password']")).sendKeys("ThisIsNotAPassword");
	    driver.findElement(By.xpath("//button[@id='btn-login']")).click();
	    
	    
	    logger.info("****Selecting the Facility from Dropdown******");
	    driver.findElement(By.xpath("//select[@id='combo_facility']")).click();
		
		List<WebElement>Options = driver.findElements(By.xpath("//select//option"));
		System.out.println("List of facility "+Options.size());
		
		for(WebElement Opt:Options) {
			String name = Opt.getText();
			
			if(name.equals("Hongkong CURA Healthcare Center")) {
				System.out.println(name);
			}
		}
		}catch(Exception e) {
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail();
		}
		
		logger.info("***Finishing the TC002_VerifywithToggle****");
	}
	
	

}
