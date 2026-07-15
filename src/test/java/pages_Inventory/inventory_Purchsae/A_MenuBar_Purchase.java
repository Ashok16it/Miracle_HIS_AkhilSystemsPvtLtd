package pages_Inventory.inventory_Purchsae;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class A_MenuBar_Purchase {
	WebDriver driver;
	public A_MenuBar_Purchase(WebDriver driver) {
		this.driver=driver;
	}
	By purchase=By.xpath("//a[contains(@class,'rmRootLink')]//span[contains(text(),'Purchase')]");
	public void purchase_Order() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		
		By purchaseOrder=By.xpath("//a/span[contains(text(),'Purchase Order')]");
		driver.findElement(purchaseOrder).click();
	}	
	public void GRN_GoodReceiptNotes() throws InterruptedException {
		Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();
		Thread.sleep(1000);
		
		By grn=By.xpath("//span[contains(normalize-space(), 'GRN (Good Receipt Notes)')]");
		driver.findElement(grn).click();
	}	
	public void purchase_Gate_pass_Entry() throws InterruptedException {
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();
		Thread.sleep(1000);
		By purchaseGatePassEntry=By.xpath("//span[contains(normalize-space(), 'Purchase Get Pass Entry')]");
		driver.findElement(purchaseGatePassEntry).click();
	}
	public void PO_From_Requisition() throws InterruptedException {
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();
		Thread.sleep(1000);
		By poFrmReqstn=By.xpath("//span[contains(normalize-space(), 'PO From Requisition')]");
		driver.findElement(poFrmReqstn).click();		
	}
    public void SupplierReturn() throws InterruptedException {	
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		By supplierReturn=By.xpath("//span[contains(normalize-space(),'Supplier Return')]");
		driver.findElement(supplierReturn).click();
	}
    public void Physical_Stock_Take() throws InterruptedException {
    	Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
    	By physicalStockTake=By.xpath("//span[contains(normalize-space(), 'Physical Stock Take')]");
    	driver.findElement(physicalStockTake).click();
    }
    public void QuotationEntry() throws InterruptedException {
		By quotationEntryLink=By.xpath("//span[contains(text(),'Quotation Entry')]");
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);	
		driver.findElement(quotationEntryLink).click();
		Thread.sleep(1000);	
	}
	public void WorkOrder() throws InterruptedException {
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		By workOrder=By.xpath("//span[contains(normalize-space(),'Work Order')]");
		driver.findElement(workOrder).click();
	}	
	public void Opening_Balance() throws InterruptedException {
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(purchase)).perform();	
		Thread.sleep(1000);
		By openingBalance=By.xpath("//span[contains(normalize-space(), 'Opening Bal./Adj.')]");
		driver.findElement(openingBalance).click();
	}	
		
	
}
