package pages_ATD;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Bed_Status_Page {

	WebDriver driver;
	public Bed_Status_Page(WebDriver driver) {	
		this.driver=driver;
	}
	public void bedBooking() throws InterruptedException {
	  WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       Thread.sleep(2000);
	  By bedStatus=By.xpath("//span[text()='Bed Status']");
	  driver.findElement(bedStatus);
	  
	  Thread.sleep(2000);
	  By vacantBed=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lblVaccant']");
	  driver.findElement(vacantBed).click();
	  Thread.sleep(9000);	
	  List<WebElement> beds=driver.findElements(By.xpath("//span[contains(text(),'AK_AutoX')]"));
	  wait.until(ExpectedConditions.visibilityOfAllElements(beds));
	  wait.until(ExpectedConditions.elementToBeClickable(beds.get(1)));
	  Thread.sleep(1000);
	  beds.get(1).click();
	  Thread.sleep(1000);
	  By admission=By.xpath("//span[text()='Admission']");
	  driver.findElement(admission).click();
	  Thread.sleep(2000);
	//....................... next Page.........................................
	  
	  driver.switchTo().frame("RadWindowForNew");
	  By UHID=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSearchPatient']");
	  driver.findElement(UHID).click();
	  
	  
	}
	
	
}
