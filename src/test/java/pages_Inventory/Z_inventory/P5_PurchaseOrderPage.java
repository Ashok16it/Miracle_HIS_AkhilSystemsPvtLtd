package pages_Inventory.Z_inventory;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P5_PurchaseOrderPage {

	WebDriver driver;
	public P5_PurchaseOrderPage(WebDriver driver)
	{	
		this.driver=driver;
	}	
	By supplier=By.xpath("(//input[contains(@class,'rcbInput')])[2]");
	By supplierName=By.xpath("(//*[contains(text(),'07AGJPS0870M1ZV')])[1]");

	By addBtn=By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_btnAddNewItem'])[1]");	
	
	public void fillForm() throws InterruptedException {	
		Thread.sleep(1000);	
		driver.findElement(supplier).sendKeys("AHUJASONS SURGICALS");
		Thread.sleep(2000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addBtn)));
		driver.findElement(addBtn).click();
		Thread.sleep(1000);		
	}	
	
	public void fillFormSecondtimes() throws InterruptedException {

		WebElement addItem2=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnAddNewItem']"));
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("arguments[0].click();", addItem2);
			
	}			
				
}
