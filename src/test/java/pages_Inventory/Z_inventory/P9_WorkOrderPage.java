package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class P9_WorkOrderPage {

	 public WebDriver driver;	
	
	public P9_WorkOrderPage(WebDriver driver) {
		this.driver=driver;	
	}
	
	By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
	By department=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDepartment_Input']");
	By descriptionBox=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtDescription']");
	By rateBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRate']");
	By workOrderType=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlWorkOrderType_Input']");
	By quantity=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtqty']");
	By addDescriptionBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNew']");
	By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	By workOrderCreatedText=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']");
	
	
	public void fillWorkOrderForm() throws InterruptedException {	
		driver.findElement(department).sendKeys("ACADEMIC RESEARCH");
		//driver.findElement(department).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(rateBox).sendKeys("38");
		//driver.findElement(rateBox).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(workOrderType).sendKeys("Maintenance");
		//driver.findElement(workOrderType).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(quantity).sendKeys("50");
		//driver.findElement(quantity).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(supplierBox).sendKeys("AHUJASONS SURGICALS");
		//driver.findElement(supplierBox).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(descriptionBox).sendKeys("Testing Work Order workFlow ");
		//driver.findElement(descriptionBox).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(addDescriptionBtn).click();
		Thread.sleep(4000);
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
		WebElement printNo=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']"));
		printNo.click();
		Thread.sleep(1000);
		
		String workOrder=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
		
		System.out.println("Work Order Status: "+workOrder);
		Assert.assertTrue(workOrder.contains("Work Order No"));
		System.out.println("Work Order Created Successfully ");
		
		
		
		
		
	}
}

