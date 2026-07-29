package pages_Inventory.Z_inventory;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class P_OPSale_forAll {
 WebDriver driver;
 
 public P_OPSale_forAll(WebDriver driver) {
	this.driver=driver;
}
 	
 public void OPDSaleWithPrescription() throws InterruptedException {
	 Thread.sleep(6000);
	 By specialisationBox=By.xpath("//input[@id='ctl00_fp1_ddlSpecilization_Input']");
	 driver.findElement(specialisationBox).click();
	 Thread.sleep(1000);
	 driver.findElement(specialisationBox).sendKeys("All");
	 Thread.sleep(1000);
	 driver.findElement(specialisationBox).sendKeys(Keys.ENTER);
	 Thread.sleep(2000);
	 
	 By dateBox=By.xpath("//input[@id='ctl00_fp1_ddlrange_Input']");
	 driver.findElement(dateBox).click();
	 Thread.sleep(1000);
	 By selectDate=By.xpath("//li[contains(text(),'Last Week')]");
	 driver.findElement(selectDate).click();
	 Thread.sleep(2000);	
	 
	 By visitType=By.xpath("//input[@id='ctl00_fp1_drpVisitType_Input']");
	 driver.findElement(visitType).click();
	 Thread.sleep(2000);
	 By OPType=By.xpath("//li[contains(@class,'rcbHovered')]");
	 driver.findElement(OPType).click();
	 Thread.sleep(1000);
	 
	 By RefreshBtn= By.xpath("//input[@id='ctl00_fp1_btnSearch']");
	 driver.findElement(RefreshBtn).click();
	 Thread.sleep(3000);
	 
	 
	 By selectPatient=By.xpath("//a[@id='ctl00_fp1_gvEncounter_ctl00_ctl08_lnkSelect']");
	 driver.findElement(selectPatient).click();
	 Thread.sleep(2000);
	 
	 WebElement prescription= driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_imgBtnAddPrescriptions']"));
	((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});",prescription);
	prescription.click();
	 Thread.sleep(3000);
//..........................Next Page: Drug Order.............................................................................. 
	 
	 driver.switchTo().frame("RadWindowForNew");
	 By brandBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlBrand_Input']");
	 driver.findElement(brandBox).click();
	 Thread.sleep(4000);
	 List<WebElement> brands=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
	 brands.get(0).click();
	 Thread.sleep(1000);
	 
	 Alert alertSwP=driver.switchTo().alert();
	 alertSwP.accept();
	 Thread.sleep(1000);
	 
	 By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtDose']");
	 driver.findElement(quantityBox).sendKeys("10");
	 
	 Thread.sleep(1000);
	 
	 By frequency=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlFrequencyId_Input']");
	 driver.findElement(frequency).click();
	 Thread.sleep(500);
	 
	 By frequencyS=By.xpath("//li[contains(text(),'0-1-0')]");
	 driver.findElement(frequencyS).click();
	 Thread.sleep(1000);
	 
	 By durationBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtDuration']"); 
	 driver.findElement(durationBox).click();
	 Thread.sleep(100);
	 driver.findElement(durationBox).sendKeys("10");
	 Thread.sleep(1000);
	 
	 By routeBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlRoute_Input']");
	 driver.findElement(routeBox).click();
	 Thread.sleep(1000);
	 List<WebElement> routs=driver.findElements(By.xpath("(//li[contains(@class,'rcbItem ')])"));
	 routs.get(0).click();
	 Thread.sleep(1000);
	 
	 By addToListBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddItem']");
	 driver.findElement(addToListBtn).click();
	 Thread.sleep(2000);
	 
	 By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave' and  @title='(Ctrl+F3)']");
	 driver.findElement(saveBtn).click();
	 System.out.println("Thank you: OP sale With Prescription created Successfully");
	 
 }
 
 public void OPDSale_WithoutPrescription() throws InterruptedException {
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
