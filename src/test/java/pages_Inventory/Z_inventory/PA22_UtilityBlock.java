package pages_Inventory.Z_inventory;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class PA22_UtilityBlock  {

	public WebDriver driver;
	
	public PA22_UtilityBlock(WebDriver driver) {
		this.driver=driver;
	}
	
	public void selectSubstituteItem() throws InterruptedException {
		Thread.sleep(2000);
		By utilityLink=By.xpath("//span[contains(text(),'Utility')]");
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(utilityLink)).perform();	
		Thread.sleep(1000);
		
		By substituteItemLink=By.xpath("//span[contains(text(),'Substitute Items')]");
		driver.findElement(substituteItemLink).click();
		Thread.sleep(1000);
		
		/*
		 * By genericBox=By.xpath(
		 * "//input[@id='ctl00_ContentPlaceHolder1_ddlGeneric_Input']");
		 * driver.findElement(genericBox).click();
		 * 
		 * List<WebElement> genericoptions=driver.findElements(By.xpath(
		 * "//li[contains(@class,'rcbItem')]")); genericoptions.get(1).click();
		 * Thread.sleep(2000);
		 * 
		 * action.moveToElement(driver.findElement(utilityLink)).perform();
		 * Thread.sleep(1000); By it
		 */ //emWiseStockLink= By.xpath("//span[contains(text(),'Item Wise Stock')]");
		
	}
	public void selectModifyBatchDetails() throws InterruptedException {
		
		By utilityLink=By.xpath("//span[contains(text(),'Utility')]");
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(utilityLink)).perform();	
		Thread.sleep(1000);
		
		By modifyBatchDetailsLink=By.xpath("//span[contains(text(),'Modify Batch Details')]");
		driver.findElement(modifyBatchDetailsLink).click();
		Thread.sleep(1000);
	}
}
