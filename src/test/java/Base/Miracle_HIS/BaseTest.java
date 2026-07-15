package Base.Miracle_HIS;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public WebDriver driver;
	public JsonNode jsonData;

	@BeforeSuite 
	public void setup() throws InterruptedException {	
       
	    
		WebDriverManager.chromedriver().setup();
		File fileInventory = new File("src\\test\\resources\\config.json");
		ObjectMapper mapper = new ObjectMapper();
		try {
			jsonData = mapper.readTree(fileInventory);		
		} catch (IOException e) {
			e.printStackTrace();			
		}

		driver = new ChromeDriver();
	        Actions action=new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		driver.get(jsonData.get("baseUrl").asText());
		Thread.sleep(1000);
	}	
	
	
	//@AfterSuite
	public void tearDown() throws InterruptedException {
     System.out.println("Test conducted Successfully.");
		if (driver != null) {
			Thread.sleep(2000);
         	//driver.quit();
		}
	}
}