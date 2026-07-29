package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class P2_DashboardPage {

	WebDriver driver;

	public P2_DashboardPage(WebDriver driver) {
		this.driver = driver;
	}

	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	By inventoryOption = By.xpath("(//*[contains(@align,'left')])[56]");
	By inventoryReports=By.xpath("//b[contains(text(),'Inventory Reports')]");

	public void selectInventory() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);

		driver.findElement(inventoryOption).click();
		Thread.sleep(2000);
	}
	
	public void selectInventoryReports() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);

		driver.findElement(inventoryReports).click();
		Thread.sleep(2000);
	}
	
	public void selectMenuBtn() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);
	}
	
	public void selectWardManagement() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);
			
		By wardManagement=By.xpath("//b[contains(text(),'Ward Management')]");
		driver.findElement(wardManagement).click();
		
	}

}
