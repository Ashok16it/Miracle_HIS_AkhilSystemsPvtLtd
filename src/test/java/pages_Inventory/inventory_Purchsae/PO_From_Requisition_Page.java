package pages_Inventory.inventory_Purchsae;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PO_From_Requisition_Page {

	WebDriver driver;
	public PO_From_Requisition_Page(WebDriver driver) {
		this.driver=driver;
	}
	
	public void fillUpTheForm() throws InterruptedException {
		Thread.sleep(2000);	
		
		By searchBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSearchPOIndent']");
		driver.findElement(searchBtn).click();
		Thread.sleep(2000);
		
		driver.switchTo().frame("RadWindow1");
		By checkBox=By.xpath("(//input[@Type='checkbox'])[3]");
		driver.findElement(checkBox).click();
		Thread.sleep(1000);
		By goForPOIndentBtn=By.xpath("//input[@id='btnForIndent']");
		driver.findElement(goForPOIndentBtn).click();
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		
		
		By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplierName_Input']");
		driver.findElement(supplierBox).click();
		Thread.sleep(2000);
		List<WebElement> suppliers=driver.findElements(By.xpath("//li[contains(@class,'rcbItem ')]"));
		suppliers.get(2).click();
		Thread.sleep(2000);
		By checkBox2=By.xpath("(//input[@type='checkbox'])[3]");
		driver.findElement(checkBox2).click();
		Thread.sleep(1000);
		By generatePOBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnGeneratePO']");
		driver.findElement(generatePOBtn).click();
		Thread.sleep(2000);
		Alert alert=driver.switchTo().alert();
		alert.accept();
		
		Thread.sleep(2000);
		By save2Btn=By.xpath("//input[contains(@value,'Save')]");
		driver.findElement(save2Btn).click();			
		Thread.sleep(3000);
		
		Alert alert2=driver.switchTo().alert();		
		alert2.accept();	
		
		
		
	}
	
	
}
