package pages_Inventory.inventory_Consignment_Details;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Raise_PO_GRN_IPissue_Page {

	WebDriver driver;

	public Raise_PO_GRN_IPissue_Page(WebDriver driver){
		this.driver=driver;
	}		
	public void fillupTheForm() throws InterruptedException {	
		Thread.sleep(2000);
		By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
		driver.findElement(supplierBox).click();
		Thread.sleep(1000);
		driver.findElement(supplierBox).sendKeys("Elements");
		Thread.sleep(1000);
		
		By referesh=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnRefresh']");
		driver.findElement(referesh).click();
		Thread.sleep(3000);
		
		By requestedQuantity=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvConsignmentDetail_ctl02_txtQtyRecevied']");
		driver.findElement(requestedQuantity).sendKeys("5");
		
		By patientName=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlPatient_Input']");
		driver.findElement(patientName).click();
		Thread.sleep(2000);
		
		List<WebElement> patientList=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
		patientList.get(2).click();
		Thread.sleep(1000);
		
		By textarea=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemarks']");
		driver.findElement(textarea).sendKeys("Hi, This is Ashok Kr.");
		Thread.sleep(1000);
		
		By raisePOBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPostPOGRN']");
		driver.findElement(raisePOBtn).click();
		Thread.sleep(2000);
		
		
		driver.switchTo().frame("RadWindowForNew");
		By passwordBtn=By.xpath("//input[@id='txtPassword']");
		driver.findElement(passwordBtn).sendKeys("Admin@123");
		Thread.sleep(1000);
		
		By okBtn=By.xpath("//input[@id='btnSave']");
		driver.findElement(okBtn).click();
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		
		By preview=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPrintPreview']");
		driver.findElement(preview).click();
		Thread.sleep(5000);
		
		
		
	}

}
