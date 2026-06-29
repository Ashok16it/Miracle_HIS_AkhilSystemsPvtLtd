package pages_Inventory.inventory_Patient_IssueN_Return;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class IPD_Issue_Page {

	WebDriver driver;
	public IPD_Issue_Page(WebDriver driver) {
		this.driver=driver;	
	}
	
	public void fillForm() throws InterruptedException {
		Thread.sleep(2000);
		By patientSearchLink=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnFindPatient']");
		driver.findElement(patientSearchLink).click();
		Thread.sleep(3000);	
		//''''''''''''''''''''''''
		driver.switchTo().frame("RadWindow1");
		By selectPatient=By.xpath("(//a[contains(text(),'Select')])[2]");	                           
		driver.findElement(selectPatient).click();	
		Thread.sleep(500);
		
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		By addNewItemBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNewItem']");
		driver.findElement(addNewItemBtn).click();
		Thread.sleep(2000);
		//...............Adding New Item....................
		
		driver.switchTo().frame("RadWindow1");
		By brandBox=By.xpath("//input[@id='ddlBrand_Input']");
		driver.findElement(brandBox).sendKeys("DOLO");
		Thread.sleep(2000);
		WebElement brandName=driver.findElement(By.xpath("//li[contains(@class,'rcbHovered  rcbTemplate')]"));
		brandName.click();
		Thread.sleep(1000);
		
		By quantityBox=By.xpath("//input[@id='gvService_ctl02_txtQty']");
		driver.findElement(quantityBox).sendKeys("1");
		Thread.sleep(1000);
		
		By addToBasket=By.xpath("//input[@id='btnSaveData']");
		driver.findElement(addToBasket).click();
		Thread.sleep(2000);
		
		By proceedBtn=By.xpath("//input[@id='btnCloseW']");
		driver.findElement(proceedBtn).click();
		
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(500);
		
		WebElement dropdown = driver.findElement(By.xpath("//select[@id='ctl00_ContentPlaceHolder1_ddlDelayReason']"));
		Select select=new Select(dropdown);
		select.selectByIndex(2);
		Thread.sleep(2000);
		
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		driver.findElement(saveBtn).click();
		Thread.sleep(1000);
		
		Alert alertOp=driver.switchTo().alert();
		alertOp.accept();	
		System.out.println("Than You All");
		Thread.sleep(5000);
		By closeBtn=By.xpath("//a[contains(@title,'Close')]");
		driver.findElement(closeBtn).click();
		
		
	}
	
}
