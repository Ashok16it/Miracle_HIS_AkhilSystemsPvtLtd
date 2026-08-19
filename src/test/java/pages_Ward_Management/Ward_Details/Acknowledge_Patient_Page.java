package pages_Ward_Management.Ward_Details;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Acknowledge_Patient_Page {

	WebDriver driver;
	public Acknowledge_Patient_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void executeTest_Acknowledge() throws InterruptedException {
		
		Thread.sleep(2000);
		System.out.println("Driver is on the Patient Page");
		List<WebElement> rows = driver.findElements(By.xpath("//span[contains(@id,'_lblPatientName')]/ancestor::tr"));
		       
		for (WebElement row : rows) {
		    // Assume status is in 7th column (change index as per your table)
		    String status = row.findElement(By.xpath("./td[8]")).getText().trim();
		    System.out.println("Status Of the Patient is : "+status);
	
		    if (status.equalsIgnoreCase("Open")) {

		        row.findElement(By.xpath(".//span[contains(@id,'_lblPatientName')]")).click();
	                   break; // first Open row only
		    }
		}
	}	
	
}
