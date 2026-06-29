package pages_Inventory.inventory_Utility;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Modify_Batch_Details_Page {

	WebDriver driver;
	public Modify_Batch_Details_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void fillTheForm() throws InterruptedException {
		
		By selectItemName=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItem_Input']");
		driver.findElement(selectItemName).sendKeys("dol");
		List<WebElement> itemOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		itemOptions.get(0).click();
		Thread.sleep(1000);
		
		By itemBatchAuditlink=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_HyperLink1']");
		driver.findElement(itemBatchAuditlink).click();
		Thread.sleep(2000);
	//>>>>>>>>>>>>>>>>>>>> Item Batch Audit >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		By storeBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDepartment_Input']");
		driver.findElement(storeBox).click();
		Thread.sleep(2000);
		
		List<WebElement> storeOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		storeOptions.get(1).click();
		Thread.sleep(2000);
		
		By itembox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItem_Input']");
		driver.findElement(itembox).sendKeys("dol");
		driver.findElement(itembox).sendKeys(Keys.ENTER);
		Thread.sleep(1000);
		driver.findElement(itembox).click();
		Thread.sleep(4000);
		
		List<WebElement> itemOptions1=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		itemOptions1.get(1).click();	
		Thread.sleep(2000);
		
		By locationBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlFacility_Input']");
		driver.findElement(locationBox).click();
		Thread.sleep(2000);
		
		List<WebElement> locationOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		locationOptions.get(1).click();
		Thread.sleep(2000);
		
		WebElement dateField = driver.findElement(
			    By.id("ctl00_ContentPlaceHolder1_dtToDate_dateInput_display"));

			((JavascriptExecutor)driver).executeScript("arguments[0].click();", dateField);

		//	dateField.sendKeys("03/08/2028");
		
		
		//By dateUpto=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_dtToDate_dateInput_display']");
		//driver.findElement(dateUpto).click();
		//Thread.sleep(1000);
		//driver.findElement(dateUpto).sendKeys(Keys.ENTER);
		//Thread.sleep(1000);
		//driver.findElement(dateUpto).sendKeys("1/02/2029");
		//Thread.sleep(1000);
		
		By modifyBatchDetailLink=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_HyperLink1']");
		driver.findElement(modifyBatchDetailLink).click();
		Thread.sleep(2000);
		System.out.println("Batch Details Modified");
		
	}
}
