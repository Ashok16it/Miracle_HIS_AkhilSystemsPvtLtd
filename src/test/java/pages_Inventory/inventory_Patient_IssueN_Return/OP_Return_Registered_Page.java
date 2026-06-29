package pages_Inventory.inventory_Patient_IssueN_Return;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OP_Return_Registered_Page {
	
	WebDriver driver;
	public OP_Return_Registered_Page(WebDriver driver) {
		this.driver=driver;
	}	
	
	public void opdDrugReturn() throws InterruptedException {
		Thread.sleep(1000);
		By binocularIcon=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_imgBtnIssuePopup']");
		driver.findElement(binocularIcon).click();
		Thread.sleep(2000);
				
		driver.switchTo().frame("RadWindow1");
		Thread.sleep(1000);
		List<WebElement> selectOption=driver.findElements(By.xpath("//a[contains(text(),'Select')]"));
		selectOption.get(3).click();
		driver.switchTo().defaultContent();
		Thread.sleep(4000);
		
		By remarkBox=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemark']");
		driver.findElement(remarkBox).sendKeys("Hi This is Ashok kr");
		Thread.sleep(1000);
		
		
		By returnQty=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvService_ctl02_txtReturnQty']");
		driver.findElement(returnQty).clear();
		driver.findElement(returnQty).sendKeys("2");
		Thread.sleep(1000);
		
		
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		driver.findElement(saveBtn).click();
		Thread.sleep(1000);
		
		Alert aleartR=driver.switchTo().alert();
		aleartR.accept();
		Thread.sleep(5000);
		System.out.println("Items returned successfully");
	//>>>>>>>>>> To Close The Printout  >>>>>>>>>>>>>>>>>>>    
		//Thread.sleep(5000);
		//By closePrint=By.xpath("//a[contains(@title,'Close')]");
	    //driver.findElement(closePrint).click();
	}
	
}
