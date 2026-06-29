package pages_Inventory.inventory_Patient_IssueN_Return;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class OP_Sale_Direct_Page {
 WebDriver driver;
 public OP_Sale_Direct_Page(WebDriver driver) {
	this.driver=driver;
}
 public void fillTheForm() throws InterruptedException {
		Thread.sleep(1000);
		By nameBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPatientName']");
		driver.findElement(nameBox).sendKeys("Mohan");
		Thread.sleep(1000);		
		
		
		By ageBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtAge']");
		driver.findElement(ageBox).click();
		Thread.sleep(500);
		driver.findElement(ageBox).sendKeys("25");
		Thread.sleep(1000);
		
		By yearBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlAgeType_Input']");
		driver.findElement(yearBox).click();
		Thread.sleep(1000);
		
		By year=By.xpath("//li[contains(text(),'Year')]");
		driver.findElement(year).click();
		Thread.sleep(1000);
		
		By genderBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlGender_Input']");
		driver.findElement(genderBox).click();
		Thread.sleep(1000);
		By selectMale=By.xpath("//li[contains(text(),'Male')]");
		driver.findElement(selectMale).click();
		Thread.sleep(1000);
		
		By doctorBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDoctor_Input']");
		driver.findElement(doctorBox).click();
		Thread.sleep(1000);
		
		List<WebElement>doctors=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
		doctors.get(2).click();
		Thread.sleep(1000);
		
		By addNewItemBtn =By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNewItem']");
		driver.findElement(addNewItemBtn).click();
		Thread.sleep(3000);
		
		//............................Page: Add Item..................
		driver.switchTo().frame("RadWindow1");
		 By brandBox=By.xpath("//input[@id='ddlBrand_Input']");
		 driver.findElement(brandBox).click();
		 Thread.sleep(500);
		 driver.findElement(brandBox).sendKeys("dolo");
		 Thread.sleep(4000);
		 List<WebElement> brands=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
		 brands.get(0).click();
		 Thread.sleep(1000);
		 
		 By quantityBox=By.xpath("//input[@id='gvService_ctl03_txtQty']");
		 driver.findElement(quantityBox).sendKeys("10");
		 Thread.sleep(1000);
		 
		 By addToBasket=By.xpath("//input[@id='btnSaveData']");
		 driver.findElement(addToBasket).click();
		 Thread.sleep(1000);
		 
		 By proceedBtn=By.xpath("//input[@id='btnCloseW']");
		 driver.findElement(proceedBtn).click();
		 Thread.sleep(3000);
		 
		 driver.switchTo().defaultContent();
		 By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		 driver.findElement(saveBtn).click();
		 Thread.sleep(2000);
		 
		 Alert alertWp=driver.switchTo().alert();
		 alertWp.accept();
		 Thread.sleep(2000);
		
		 System.out.println("Thank you: OP sale Without Prescription created Successfully");
		 
 }
}
