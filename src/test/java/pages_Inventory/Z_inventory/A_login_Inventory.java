package pages_Inventory.Z_inventory;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class A_login_Inventory {

	WebDriver driver;
	public A_login_Inventory(WebDriver driver) {
		this.driver=driver;
	}
	// Locators of Login Page.
		By username = By.xpath("//input[@id='txtUserID']");
		By password = By.xpath("//input[@id='txtPassword']");
	    //By loginBtn = By.xpath("//input[@id='btnLogin']");
		By loginBtn = By.xpath("//input[@id='btnvalid']");
		
		// Login Methods

		public void login(String user, String pass) throws InterruptedException {
			driver.findElement(username).click();
			driver.findElement(username).sendKeys(user);
			Thread.sleep(1000);

			driver.findElement(password).click();
			driver.findElement(password).sendKeys(pass);
			Thread.sleep(1000);
			
			driver.findElement(password).sendKeys(Keys.ENTER);
			Thread.sleep(2000);

			JavascriptExecutor jsL = (JavascriptExecutor) driver;
			jsL.executeScript("window.scrollBy(0,300)");
			Thread.sleep(1000);
			driver.findElement(loginBtn).click();
		}

		By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
		By inventoryOption = By.xpath("(//*[contains(@align,'left')])[56]");
		By inventoryReports=By.xpath("//b[contains(text(),'Inventory Reports')]");
		By EMROption=By.xpath("//b[contains(text(),' EMR')]");

		public void selectInventory() throws InterruptedException {
			driver.findElement(menuBtn).click();
			Thread.sleep(1000);

			driver.findElement(inventoryOption).click();
			Thread.sleep(2000);
		}
		public void selectEMR() throws InterruptedException {
			driver.findElement(menuBtn).click();
			Thread.sleep(1000);

			driver.findElement(EMROption).click();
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
		 By selectStore=By.xpath("(//input[contains(@type,'text')])[3]");
		 By submitBtn=By.xpath("(//input[contains(@type,'submit')])[2]");
		 
		 
		// Methode to Select Type.
		 public void selectStore() throws InterruptedException {
			 WebDriverWait waitlog=new WebDriverWait(driver,Duration.ofSeconds(15));
			 waitlog.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectStore)));
			 driver.findElement(selectStore).sendKeys("Medical Store");
			 
			 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
			 Thread.sleep(1000);
			 driver.findElement(submitBtn).click();
			 Thread.sleep(2000);
		 }
		public void selectPreferedStore(String store) throws InterruptedException {
			 WebDriverWait waitlog=new WebDriverWait(driver,Duration.ofSeconds(15));
			 waitlog.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectStore)));
			 driver.findElement(selectStore).sendKeys(store);
			 
			 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
			 Thread.sleep(1000);
			 driver.findElement(submitBtn).click();
			 Thread.sleep(2000);
		 }
		} 	
		
	
	
	

