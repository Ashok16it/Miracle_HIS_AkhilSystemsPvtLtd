package pages_Inventory.inventory_Patient_IssueN_Return;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OP_Sale_Registered_Patient_Page  {

	WebDriver driver;
	public OP_Sale_Registered_Patient_Page(WebDriver driver) {
		this.driver=driver;
	}

	public void registered_Patient() throws InterruptedException {
		Thread.sleep(2000);
		By patientSearchLink=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnFindPatient']");
		driver.findElement(patientSearchLink).click();
		Thread.sleep(3000);
		
		driver.switchTo().frame("RadWindow1");
		Thread.sleep(500);
		List<WebElement> selectPatients=driver.findElements(By.xpath("//a[contains(text(),'Select')]"));
		selectPatients.get(1).click();
		//By selectPatient=By.xpath("(//a[contains(text(),'Select')])[2]");	                           
		//driver.findElement(selectPatient).click();		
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
		Thread.sleep(2000);
		
		By quantityBox=By.xpath("//input[@id='gvService_ctl03_txtQty']");
		driver.findElement(quantityBox).sendKeys("2");
		Thread.sleep(1000);
		
		By addToBasket=By.xpath("//input[@id='btnSaveData']");
		driver.findElement(addToBasket).click();
		Thread.sleep(2000);
		
		By proceedBtn=By.xpath("//input[@id='btnCloseW']");
		driver.findElement(proceedBtn).click();
		
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(500);
		
		By doctorBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDoctor_Input']");
		driver.findElement(doctorBox).click();
		Thread.sleep(1000);
		List<WebElement> doctors=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
		//By doctor=By.xpath("//td[contains(text(),' Abhinav ( drabhinav )')]");
		//driver.findElement(doctor).click();
		doctors.get(2).click();
		Thread.sleep(1000);
		
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		Alert alertOp=driver.switchTo().alert();
		alertOp.accept();	
		System.out.println("Thank You All");
		
		Thread.sleep(5000);
		
		//WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
		//closeReceipt.click();
		//Thread.sleep(2000);
	
	
	
}}