package pages_Inventory.inventory_Quotation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class A_Menubar_Quotation {

	WebDriver driver;
	public A_Menubar_Quotation(WebDriver driver) {
		this.driver=driver;
	}
	By quotation=By.xpath("//span[contains(text(),'Quotation') and contains(@class,'rmText rmExpandDown')]");
	public void request_for_quotation() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(quotation)).perform();	
		Thread.sleep(1000);
		
		By requestForQuotation=By.xpath("//span[contains(normalize-space(),'Request For Quotation')]");
		driver.findElement(requestForQuotation).click();
		Thread.sleep(1000);
	}	
}
