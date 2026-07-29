package pages_Inventory.Z_inventory;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class P_B6_OP_Sale  {

	WebDriver driver;
	public P_B6_OP_Sale(WebDriver driver) {
		this.driver=driver;
	}
	public void DirectSaleDrugForOpUnregisteredPatient() throws InterruptedException {
		Thread.sleep(2000);
	By nameBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPatientName']");
	driver.findElement(nameBox).sendKeys("xyz xyz");
		
	By ageBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtAge']");
	driver.findElement(ageBox).sendKeys("20");
	
	By yearBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlAgeType_Input']");
	driver.findElement(yearBox).click();
	Thread.sleep(1000);
	
	By year=By.xpath("//li[contains(text(),'Year')]");
	driver.findElement(year).click();
	
	By genderBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlGender_Input']");
	driver.findElement(genderBox).click();
	
} 
	public void saleDrugForRegisteredOP_Patient() throws InterruptedException {
		Thread.sleep(2000);
		By patientSearchLink=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnFindPatient']");
		driver.findElement(patientSearchLink).click();
		Thread.sleep(3000);
		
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
		driver.findElement(quantityBox).sendKeys("30");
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
		
		Alert alertOp=driver.switchTo().alert();
		alertOp.accept();	
		System.out.println("Thank You All");
		
		
	}
	
	
}