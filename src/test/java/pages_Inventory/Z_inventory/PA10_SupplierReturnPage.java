package pages_Inventory.Z_inventory;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class PA10_SupplierReturnPage {
    	
	public WebDriver driver;
	public PA10_SupplierReturnPage(WebDriver driver) {
		this.driver=driver;
	}
	
	By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
	By ststusType=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_ddlStatusType_Arrow']");
	By reasonsBox=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_ddlReason_Arrow']");
	
	By manualGRNNumBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvReturnSupplier_ctl02_txtManualGrn']");
	By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvReturnSupplier_ctl02_txtQty']");
	By remarkBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvReturnSupplier_ctl02_txtItemRemarks']");
	By grnNoSelect=By.xpath("//select[@id='ctl00_ContentPlaceHolder1_gvReturnSupplier_ctl02_ddlgrnItem']");
	By savBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	
		
	public void fillSupplierReturnForm() throws InterruptedException {
		
		driver.findElement(supplierBox).sendKeys("AHUJASONS SURGICALS");;
		Thread.sleep(2000);
		
		By GRNNumBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlgrnno_Input']");
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(GRNNumBox)).perform();
		driver.findElement(GRNNumBox).click();
		Thread.sleep(3000);
		driver.findElement(GRNNumBox).click();
		Thread.sleep(1000);
		Thread.sleep(3000);
		
		// Get dropdown elements
		By GRNElements=By.xpath("//li[@class='rcbItem ']");
		List<WebElement> grnElements = driver.findElements(GRNElements);	
		Thread.sleep(1000);
		WebElement firstOption = grnElements.get(0);	
		firstOption.click();		
		Thread.sleep(1000);
							
		
		WebElement reason = driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlReason_Input']"));
		reason.click();
		Thread.sleep(3000);
		WebElement reasonDropdown=driver.findElement(By.xpath("//li[contains(text(),'Not Required')]"));
		reasonDropdown.click();
		Thread.sleep(2000);	
		
		WebElement status = driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlStatusType_Input']"));
		status.click();
		Thread.sleep(2000);
		WebElement returnItemDropdown=driver.findElement(By.xpath("//li[contains(text(),'Return Against Item')]"));
		returnItemDropdown.click();
		Thread.sleep(1000);	
			
							
		WebElement scrollableSection = driver.findElement(By.xpath("//div[@class='table-outer']"));
		// Move horizontally to right
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollLeft = arguments[0].scrollLeft + 500;",scrollableSection);
		
		//Select from GRN No Dropdown	
		
		Select select21=new Select(driver.findElement(grnNoSelect));	
		select21.selectByIndex(0);
		Thread.sleep(1000);	
				
		// Wrirting Manual Grn Number.
		String ManualGrn=driver.findElement(GRNNumBox).getText();
		driver.findElement(manualGRNNumBox).sendKeys(ManualGrn);
		Thread.sleep(1000);
		
		driver.findElement(remarkBox).sendKeys("Products are Expired");
		Thread.sleep(1000);
	
		WebElement selectQuantity=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvReturnSupplier_ctl02_txtQty']"));
		selectQuantity.clear();
		Thread.sleep(1000);
		selectQuantity.sendKeys("2");
		//Move horizontally to Left.
		js.executeScript( "arguments[0].scrollLeft = arguments[0].scrollLeft - 500;",scrollableSection);
		Thread.sleep(1000);
		
		driver.findElement(savBtn).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPost']")).click();
		Thread.sleep(2000);
		Alert alert=driver.switchTo().alert();
		alert.accept();
		Thread.sleep(4000);
		
		WebElement textSuccessfully=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMsg']"));
		String successfultext=textSuccessfully.getText();
		
		Assert.assertTrue(successfultext.contains("Posted"));
		System.out.println("Supplier Return Posted Successfully");
		
			
	}
	
}
