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

public class TC003_BookAppointment extends BaseClass {

	
	@Test(groups= {"Functional"})
	public void bookAppointment() {
		
		logger.info("***Starting TC003_BookAppointment*****");
		
		
		  try {
		  //login
		  driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
	      driver.findElement(By.xpath("//input[@id='txt-username']")).sendKeys("John Doe");
	      driver.findElement(By.xpath("//input[@id='txt-password']")).sendKeys("ThisIsNotAPassword");
	      driver.findElement(By.xpath("//button[@id='btn-login']")).click();
	      
	      //Selecting dropdown options
	      driver.findElement(By.xpath("//select[@id='combo_facility']")).click();
			
		  List<WebElement>Options = driver.findElements(By.xpath("//select//option"));
		  
		  for(WebElement opt:Options) {
			  String name = opt.getText();
			  if(name.equals("Seoul CURA Healthcare Center")) {
				  opt.click();
			  }
		  }
		  //Selecting Check box
		  driver.findElement(By.xpath("//input[@id='chk_hospotal_readmission']")).click();
		  
		  //Selecting Radio Button
		  driver.findElement(By.xpath("//input[@value='Medicaid']")).click();
		  
		  driver.findElement(By.xpath("//input[@name='visit_date']")).click();
		  
		  }catch(Exception e) {
			  logger.error("Test Failed");
			  logger.debug("Debug logs");
			  Assert.fail();
		  }
		  logger.info("***Finishing TC003_BookAppointment*****");
		
		  }
		  
		  
		  
		  
		  
		  
	
}
