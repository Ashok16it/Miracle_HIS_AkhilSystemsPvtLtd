package tests_Inventory.Z_Inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;

public class fastLogin extends BaseTest{
	@Test
	public void fastLoginToInventoryModule() throws InterruptedException
	{
		// Locators of Login Page.
		By username = By.xpath("//input[@id='txtUserID']");
		By password = By.xpath("//input[@id='txtPassword']");
		By loginBtn = By.xpath("//input[@id='btnLogin']");

		// Login Methods
			driver.findElement(username).click();
			driver.findElement(username).sendKeys("Admin");
			//Thread.sleep(1000);

			driver.findElement(password).click();
			driver.findElement(password).sendKeys("Admin@123");
			//Thread.sleep(1000);
			
			driver.findElement(password).sendKeys(Keys.ENTER);
			Thread.sleep(500);

			JavascriptExecutor jsL = (JavascriptExecutor) driver;
			jsL.executeScript("window.scrollBy(0,300)");
			Thread.sleep(500);
			driver.findElement(loginBtn).click();
			
			By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
			By inventoryOption = By.xpath("(//*[contains(@align,'left')])[56]");
			By inventoryReports=By.xpath("//b[contains(text(),'Inventory Reports')]");

		
				driver.findElement(menuBtn).click();
				Thread.sleep(500);

				driver.findElement(inventoryOption).click();
				Thread.sleep(500);
	//.........................................................................
				 
				 By selectStore=By.xpath("(//input[contains(@type,'text')])[3]");
				 By submitBtn=By.xpath("(//input[contains(@type,'submit')])[2]");
					 
					 driver.findElement(selectStore).sendKeys("Medical Store");
					 
					 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
					 Thread.sleep(500);
					 driver.findElement(submitBtn).click();
					 Thread.sleep(1000);

	}}