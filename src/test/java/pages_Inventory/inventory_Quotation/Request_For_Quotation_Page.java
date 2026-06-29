package pages_Inventory.inventory_Quotation;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Request_For_Quotation_Page {

	WebDriver driver;
 public Request_For_Quotation_Page(WebDriver driver) {
	 this.driver=driver;
 }
 
 By postBtn=By.xpath("//input[@Id='ctl00_ContentPlaceHolder1_btnPost']");
 By searchPOIndent=By.xpath("//input[@Id='ctl00_ContentPlaceHolder1_btnSearchPOIndent']");
 public void fillupTheForm() throws InterruptedException {
	 By searchBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSearch']");
	 driver.findElement(searchBtn).click();
	 Thread.sleep(2000);
     List<WebElement> selectOptions=driver.findElements(By.xpath("//a[contains(normalize-space(),'Select')]"));
     selectOptions.get(0).click();
     Thread.sleep(3000);    		
     driver.findElement(postBtn).click();   
 }	
 By addItemBtn =By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddItem']");
 By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
 	public void fillTheFormDirect() throws InterruptedException {
 		By ItemBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_cboItem_Input']");
 		driver.findElement(ItemBox).click();
 		Thread.sleep(500);
 		driver.findElement(ItemBox).sendKeys("dolo");
 		Thread.sleep(4000);
 List<WebElement> itemsList=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));	
 		itemsList.get(1).click();
 		Thread.sleep(1000);
 		
 		By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtQty']");	
 		driver.findElement(quantityBox).click();
 		//Thread.sleep(500);
 		driver.findElement(quantityBox).sendKeys("5000");
 		Thread.sleep(1000);
 		
 		By itemRemark=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRemark']");
 		driver.findElement(itemRemark).sendKeys("This Quotation is Posted By Ashok kr");
 		Thread.sleep(1000);
 		
 		driver.findElement(addItemBtn).click();
 		Thread.sleep(2000);
 		
 		driver.findElement(saveBtn).click();
 		Thread.sleep(2000);
 		
 		Alert alert=driver.switchTo().alert();
 		alert.accept();
 		Thread.sleep(1000);
 	 driver.switchTo().frame("RadWindowForNew");
 		 By searchBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSearch']");
 		 driver.findElement(searchBtn).click();
 		 driver.switchTo().defaultContent();
 		 Thread.sleep(2000);
 	     List<WebElement> selectOptions=driver.findElements(By.xpath("//a[contains(normalize-space(),'Select')]"));
 	     selectOptions.get(1).click();
 	     Thread.sleep(3000);    
 	     driver.findElement(postBtn).click();
 		
 	}
 
 
 
}


