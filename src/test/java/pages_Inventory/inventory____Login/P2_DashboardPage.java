package pages_Inventory.inventory____Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P2_DashboardPage {

	WebDriver driver;

	public P2_DashboardPage(WebDriver driver) {
		this.driver = driver;
	}

	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	By inventoryOption = By.xpath("(//*[contains(@align,'left')])[56]");
	By inventoryReports=By.xpath("//b[contains(text(),'Inventory Reports')]");
	By EMROption=By.xpath("//b[contains(text(),' EMR')]");

	public void Inventory() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);

		driver.findElement(inventoryOption).click();
		Thread.sleep(2000);
	}
	
	public void InventoryReports() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);

		driver.findElement(inventoryReports).click();
		Thread.sleep(2000);
	}
	
	public void MenuBtn() throws InterruptedException {
		Thread.sleep(1000);
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);
	}
	
	public void WardManagement() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);
			
		By wardManagement=By.xpath("//b[contains(text(),'Ward Management')]");
		driver.findElement(wardManagement).click();
		
	}

	public void EMR() throws InterruptedException {
		driver.findElement(menuBtn).click();
		Thread.sleep(1000);

		driver.findElement(EMROption).click();
		Thread.sleep(2000);
	}
	 By selectStore=By.xpath("(//input[contains(@type,'text')])[3]");
	 By submitBtn=By.xpath("(//input[contains(@type,'submit')])[2]");
	  
	// Methode to Select Type.
	 public void selectedStore() throws InterruptedException {
		 WebDriverWait waitlog=new WebDriverWait(driver,Duration.ofSeconds(15));
		 waitlog.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectStore)));
		 driver.findElement(selectStore).sendKeys("Medical Store");
		 
		 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
		 Thread.sleep(1000);
		 driver.findElement(submitBtn).click();
		 Thread.sleep(2000);
	 }
	public void PreferedStore(String store) throws InterruptedException {
		 WebDriverWait waitlog=new WebDriverWait(driver,Duration.ofSeconds(15));
		 waitlog.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectStore)));
		 driver.findElement(selectStore).sendKeys(store);
		 
		 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
		 Thread.sleep(1000);
		 driver.findElement(submitBtn).click();
		 Thread.sleep(2000);
	 }
	
	 
		public void Change_Store() throws InterruptedException {
			Thread.sleep(2000);
			By changeStore=By.xpath("(//span[contains(text(),'Change Store')])[1]");
			By rightArrow=By.xpath("(//a[contains(text(),'&nbsp;')])[2]");
			driver.findElement(rightArrow).click();
			Thread.sleep(500);
			driver.findElement(rightArrow).click();
			Thread.sleep(500);
			driver.findElement(rightArrow).click();
			Thread.sleep(1000);
			Actions action=new Actions(driver);
			action.moveToElement(driver.findElement(changeStore)).perform();	
			Thread.sleep(1000);
			
			driver.findElement(changeStore).click();
		}	
		
}
