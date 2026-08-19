package pages_Inventory.Purchsae_Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

     public class Work_Order_Page {
          WebDriver driver;
      public Work_Order_Page(WebDriver driver) {
	      this.driver=driver;
 } 
 public void createWorkOrderForm() throws InterruptedException {

		By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
		By department=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDepartment_Input']");
		By descriptionBox=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtDescription']");
		By rateBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRate']");
		By workOrderType=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlWorkOrderType_Input']");
		By quantity=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtqty']");
		By addDescriptionBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNew']");
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		By workOrderCreatedText=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']");	
//.....................................................................................................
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
		
		By discountPerUnit=By.xpath("//input[contains(@id,'_Txtdiscount')]");
		driver.findElement(discountPerUnit).sendKeys("100");
		
		Thread.sleep(2000);
		
		driver.findElement(descriptionBox).sendKeys("Testing Work Order workFlow ");
		//driver.findElement(descriptionBox).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		
		
		driver.findElement(addDescriptionBtn).click();
		Thread.sleep(4000);
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
		String workOrder=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();	
		System.out.println("Work Order Status: "+workOrder);
		Assert.assertTrue(workOrder.contains("Work Order No"));
		System.out.println("Work Order Created Successfully ");
		WebElement printYes=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnYes']"));
		printYes.click();	
		Thread.sleep(3000);
			
		
		 WebElement closePrint=driver.findElement(By.xpath("//a[@title='Close']"));
		 closePrint.click();
					
 }
}
