package pages_Ward_Management.Ward_Details;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A_Open_WardDetails {

	WebDriver driver;

	public A_Open_WardDetails(WebDriver driver) {
		this.driver = driver;
	}

	By wardDetails = By.xpath("//span[text()='Ward Details']");
   public void acknowledgePatient() throws InterruptedException {
	   Thread.sleep(2000);
	   driver.findElement(wardDetails).click();
	   Thread.sleep(1000);
	   By paitentColumn=By.xpath("//a[text()='Patient']");
	   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
   }	
}
