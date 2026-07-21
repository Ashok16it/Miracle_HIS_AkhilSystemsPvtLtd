package tests_Ward_Management;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class login {

	
WebDriver driver;
public void acknowledgePatient() throws InterruptedException {
	
	List<WebElement> rows = driver.findElements(By.xpath("//span[contains(@id,'_lblPatientName')]/ancestor::tr"));

	for (WebElement row : rows) {
	    // Assume status is in 7th column (change index as per your table)
	    String status = row.findElement(By.xpath("./td[8]")).getText().trim();
	    if (status.equalsIgnoreCase("Open")) {
	        row.findElement(By.xpath(".//span[contains(@id,'_lblPatientName')]")).click();
	        break; // first Open row only
	    }
	}
	
	Thread.sleep(3000);
}
	
}
