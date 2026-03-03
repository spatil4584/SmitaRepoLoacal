package StepDefinitions;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import support.BaseClass;

public class Hooks {

	@Before(order=0)
	public void setup() throws InterruptedException
	{
		if(BaseClass.driver==null)
		{
			ChromeOptions options = new ChromeOptions();
			boolean headless =Boolean.parseBoolean(System.getProperty("headless", "false"));
			if(headless)
			{
				options.addArguments("--headless=new");
				options.addArguments("window-size=1920,1080");
			}
			else
			{
				options.addArguments("--start-maximized");
			}
			BaseClass.driver=new ChromeDriver(options);
			Thread.sleep(10000);
		}
	}
	
	@After(order=100)
	public void takeScreenshotOnFailure(Scenario scenario)
	{
		WebDriver driver= BaseClass.driver;
		if(scenario.isFailed() && driver instanceof TakesScreenshot)
		{
			byte[] png=((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(png, "image/png", "Failure Screenshot");
			try {
				File src =((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				String timestamp =LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss"));
				String safeScenario = scenario.getName().replaceAll("^a-zA-Z0-9-_\\.", "_");
				File dest =new File ("src/test/resources/Screenshot/"+safeScenario+"_"+timestamp+".png");
				dest.getParentFile().mkdirs();
				FileHandler.copy(src, dest);
			}
			catch(IOException e){
				System.err.println("Failed to save screenshot to file"+ e.getMessage());
			}
		}
	}
	
	@After(order= Integer.MIN_VALUE)
	public void tearDown(){
		WebDriver driver =BaseClass.driver;
		if(driver !=null)
		{
			driver.quit();
			BaseClass.driver=null;
		}
	}
	
}
