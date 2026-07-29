package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class P4_TransactionPage {
      WebDriver driver;
      public P4_TransactionPage(WebDriver driver)
      {
    	  this.driver=driver;	
      }	
	By purchase=By.xpath("//a[contains(@class,'rmRootLink')]//span[contains(text(),'Purchase')]");
	By purchaseOrder=By.xpath("(//*[contains(text(),'Purchase Order')])[2]");
	By grn= By.xpath("//span[contains(text(),'GRN (Good Receipt Notes)')]");
	By workOrder=By.xpath("//span[contains(text(),'Work Order')]");
	By supplierReturn=By.xpath("//span[contains(text(),'Supplier Return')]");
	
	public void selectPurchase() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(purchaseOrder).click();
	}	
	public void selectGRN() throws InterruptedException {
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();
		Thread.sleep(1000);
		driver.findElement(grn).click();
	}	
	
	public void selectWorkOrder() throws InterruptedException {
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(workOrder).click();
	}
	
	public void selectSupplierReturn() throws InterruptedException {
		
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(supplierReturn).click();
	}
	
	public void selectQuotationEntry() throws InterruptedException {
		By quotationEntryLink=By.xpath("//span[contains(text(),'Quotation Entry')]");
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(quotationEntryLink).click();
		Thread.sleep(1000);
		
	}
	
}
	