package pages_Inventory.inventory_Requisition_And_Approval;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Department_Requisition_Status_Page {

	WebDriver driver;
	public Department_Requisition_Status_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void fillUpTheForm() throws InterruptedException {
		
		By filter=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSearch']");
		driver.findElement(filter).click();
		Thread.sleep(1000);
		By calenderBoxFrom=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_txtFromDate_dateInput_display']");
		driver.findElement(calenderBoxFrom).click();
		Thread.sleep(1000);
		
		By  calArrow=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_txtFromDate_calendar_FNP']");
		driver.findElement(calArrow).click();
		driver.findElement(calArrow).click();
		Thread.sleep(1000);
		driver.findElement(calArrow).click();
		driver.findElement(calArrow).click();
		Thread.sleep(1000);
		
		By selectDate=By.xpath("(//a[contains(text(),'8')])[1]");
		driver.findElement(selectDate).click();
		
		
	}
	
}	
