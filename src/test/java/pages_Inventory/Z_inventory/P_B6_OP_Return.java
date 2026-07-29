package pages_Inventory.Z_inventory;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P_B6_OP_Return {
	
	WebDriver driver;
	public P_B6_OP_Return(WebDriver driver) {
		this.driver=driver;
	}
	
	public void opdDrugReturn() throws InterruptedException {
		Thread.sleep(1000);
		By binocularIcon=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_imgBtnIssuePopup']");
		driver.findElement(binocularIcon).click();
		Thread.sleep(2000);	
		
		driver.switchTo().frame("RadWindow1");
		By selectLink=By.xpath("//a[contains(text(),'Select')]");
		driver.findElement(selectLink).click();
		Thread.sleep(500);
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		
		
		By returnQty=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvService_ctl02_txtReturnQty']");
		driver.findElement(returnQty).sendKeys("2");
		Thread.sleep(1000);
		
		By remarkBox=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemark']");
		driver.findElement(remarkBox).sendKeys("Hi This is Ashok kr");
		Thread.sleep(1000);
		
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		driver.findElement(saveBtn).click();
		Thread.sleep(1000);
		
		Alert aleartR=driver.switchTo().alert();
		aleartR.accept();
		Thread.sleep(1000);
		System.out.println("Items returned successfully");
		
		
	}
	
}
