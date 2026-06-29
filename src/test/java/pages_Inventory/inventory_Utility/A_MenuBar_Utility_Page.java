package pages_Inventory.inventory_Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class A_MenuBar_Utility_Page {
  WebDriver driver;
  public A_MenuBar_Utility_Page(WebDriver driver) {
	  this.driver=driver;
  }
  
  By utilities=By.xpath("//span[contains(normalize-space(),'Utility')]");
	public void modify_Batch_Details() throws InterruptedException {
		
			Thread.sleep(3000);	
			Actions action=new Actions(driver);
			action.moveToElement(driver.findElement(utilities)).perform();	
			Thread.sleep(1000);
			
			By modifyBatchDetails=By.xpath("//span[contains(normalize-space(),'Modify Batch Details')]");
			driver.findElement(modifyBatchDetails).click();
		}
		
	public void ItemWise_Stock() throws InterruptedException {
		
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(utilities)).perform();	
		Thread.sleep(1000);
		By itemWiseStock=By.xpath("//span[contains(normalize-space(),'Item Wise Stock')]");	
		driver.findElement(itemWiseStock).click();
	}
	
	
	public void Substitute_Items() throws InterruptedException {
		
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(utilities)).perform();	
		Thread.sleep(1000);
		By substituteItems=By.xpath("//span[contains(normalize-space(),'Substitute Items')]");
		driver.findElement(substituteItems).click();
	}
	public void ItemReorderLevel() throws InterruptedException {
		
		Thread.sleep(3000);	
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(utilities)).perform();	
		Thread.sleep(1000);
		
		By itemReorderLevel=By.xpath("//span[contains(normalize-space(),'Item Reorder Level')]");
		driver.findElement(itemReorderLevel).click();
	}
	
}	
