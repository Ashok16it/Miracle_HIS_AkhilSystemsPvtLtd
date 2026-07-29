 package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class PA_TC10_QutationRequestPage {
    
	public WebDriver driver;
	public PA_TC10_QutationRequestPage(WebDriver driver) {
		this.driver=driver;
	}
	By quotationMenu=By.xpath("(//span[contains(text(),'Quotation')])[2]");
	
	public void selectQuotation() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(quotationMenu)).perform();	
		Thread.sleep(1000);
		
		WebElement requestForQuotation=driver.findElement(By.xpath("//span[contains(text(),'Request For Quotation')]"));
		requestForQuotation.click();
		
		//...................Request For Quotation  :Page......................
		
		//WebElement genericName=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlGeneric_Input']"));
		//genericName.click();
		//Thread.sleep(2000);
		//List<WebElement> genericList=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		//genericList.get(2).click();
		Thread.sleep(2000);
		WebElement itemBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_cboItem_Input']"));
		itemBox.sendKeys("dolo");
		Thread.sleep(6000);
		
		List<WebElement> itemList=driver.findElements(By.xpath("//li[@class='rcbItem  rcbTemplate']"));
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.invisibilityOfAllElements(itemList));
		itemList.get(3).click();
		Thread.sleep(2000);
		
		WebElement quantityBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtQty']"));
		quantityBox.sendKeys("20");
		Thread.sleep(1000);
		
		WebElement itemRemark=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRemark']"));
		itemRemark.sendKeys("Hi! This is Ashok Kr.");
		Thread.sleep(1000);
		
		WebElement addItemBtn=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddItem']"));
		addItemBtn.click();
		Thread.sleep(2000);
		
		WebElement saveBtn=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']"));
		saveBtn.click();                                            
		Thread.sleep(2000);
		
		Alert alert=driver.switchTo().alert();
		alert.accept();
		Thread.sleep(1000);
		
		WebElement recordSavedText=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']"));
		String savedText=recordSavedText.getText();
		System.out.println("Record Status:"+recordSavedText);
		
		SoftAssert softAssert=new SoftAssert();
		softAssert.assertTrue(savedText.contains("Record save"));
		System.out.println("Thank You So Much");
	}	
	
	
}
