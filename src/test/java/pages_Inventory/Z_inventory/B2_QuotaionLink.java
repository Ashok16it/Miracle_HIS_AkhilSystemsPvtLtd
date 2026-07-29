package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Base.Miracle_HIS.BaseTest;

public class B2_QuotaionLink extends BaseTest {

	WebDriver driver;
	public B2_QuotaionLink(WebDriver driver) {
		this.driver=driver;	
			
	}
	
    By quotationMenu=By.xpath("(//span[contains(text(),'Quotation')])[2]");
	
	public void requestForQuotation() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(quotationMenu)).perform();	
		Thread.sleep(1000);
		WebElement requestForQuotation=driver.findElement(By.xpath("//span[contains(text(),'Request For Quotation')]"));
		requestForQuotation.click();		
}
	public void quotationReceivedRateEntry() throws InterruptedException {
		
		By quotationReceivedRateEntry=By.xpath("//span[contains(text(),'Quotation Received Rate Entry')]");
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(quotationMenu)).perform();	
		Thread.sleep(1000);
		driver.findElement(quotationReceivedRateEntry).click();
	}
	public void quotationComparison() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(quotationMenu)).perform();	
		Thread.sleep(1000);
		
		By quotationComparison=By.xpath("//span[contains(text(),'Quotation Comparison')]");
		driver.findElement(quotationComparison).click();
		
	}
	
}