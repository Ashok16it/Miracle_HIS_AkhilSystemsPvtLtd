package pages_Inventory.inventory_Patient_IssueN_Return;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class IPD_Issue_RequestFromWard_Page {

	WebDriver driver;
	public IPD_Issue_RequestFromWard_Page(WebDriver driver) {
		this.driver=driver;
	}
	
	public void fillForm() throws InterruptedException {
	 Thread.sleep(2000);
	 By requestFromWard=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnRequestFromWard']");
	 driver.findElement(requestFromWard).click();
	 Thread.sleep(2000);
//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> Request From Ward: Page >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> 
	 driver.switchTo().frame("RadWindow1");
	 Thread.sleep(1000);
	 By dateFromCal=By.xpath("//a[@id='txtFromDate_popupButton']");
	 driver.findElement(dateFromCal).click();
	 Thread.sleep(1000);
	 
	 By dateArrow=By.xpath("//a[@id='txtFromDate_calendar_NP']");
	 driver.findElement(dateArrow).click();
	 Thread.sleep(1000);
	 
	 By date=By.xpath("(//a[contains(text(),'31')])[1]");
	 driver.findElement(date).click();
	 Thread.sleep(2000);
	 
	 By filterBtn=By.xpath("//input[@id='btnSearch']");
	 driver.findElement(filterBtn).click();
	 Thread.sleep(4000);
	 
	 //By selectPatient=By.xpath("//a[@id='gvEncounter_ctl00_ctl04_btnSelect']");
	// driver.findElement(selectPatient).click();
	// driver.switchTo().frame("RadWindow1");
	 List<WebElement> selectOptions=driver.findElements(By.xpath("//a[contains(text(),'Select')]"));
	 selectOptions.get(1).click();                                                                       // Select Patient By Index;
	 Thread.sleep(3000);
//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> IPD Issue: Page >>>>>>>>>>>>>>>>>>>>>>	
		driver.switchTo().defaultContent();
		Thread.sleep(1000);
			
		WebElement delayReason=driver.findElement(By.xpath("//select[@id='ctl00_ContentPlaceHolder1_ddlDelayReason']"));
		delayReason.click();
		Thread.sleep(1000);
		Select select=new Select(delayReason);
		select.selectByIndex(1);
		Thread.sleep(3000);
		
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
	     Alert alert=driver.switchTo().alert();
	     alert.accept();
	     Thread.sleep(2000);
	     
	}		
	
	
}
