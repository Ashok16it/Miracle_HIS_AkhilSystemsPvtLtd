package pages_Billing;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IP_Billing_Page {
  WebDriver driver;
  
  public IP_Billing_Page(WebDriver driver) {
	  this.driver=driver;
  }
 public void fillTheForm_IPBilling() throws InterruptedException {
	 Thread.sleep(2000);
		By ipBilling=By.xpath("(//a[contains(normalize-space(),'IP Billing')])[2]");
		driver.findElement(ipBilling).click();	
		
		By binocular=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnFind']");
		driver.findElement(binocular).click();
		
		Thread.sleep(3000);
		driver.switchTo().frame("RadWindow1");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		List<WebElement> selectLinks=driver.findElements(By.xpath("//a[contains(normalize-space(),'Select')]"));
		
		wait.until(ExpectedConditions.visibilityOfAllElements(selectLinks));
		selectLinks.get(1).click();
		driver.switchTo().defaultContent();
		
	    By caluculateRentYes=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnYes']");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(caluculateRentYes));
	    driver.findElement(caluculateRentYes).click();
	    Thread.sleep(3000);
	    
	    By investigationIcon=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnAddInvService']");
	    driver.findElement(investigationIcon).click();
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindow1"));
	    Thread.sleep(1000);
	    
	    By addAnerobic=By.xpath("(//a[contains(@id,'ibtnAddToList')])[2]");
	    driver.findElement(addAnerobic).click();
	    Thread.sleep(3000);
	    
	    By addCompleteBloodCount=By.xpath("(//a[contains(@id,'ibtnAddToList')])[5]");
	    driver.findElement(addCompleteBloodCount).click();
	    Thread.sleep(3000);
	    
	    By addLipidProfile=By.xpath("(//a[contains(@id,'ibtnAddToList')])[12]");
	    driver.findElement(addLipidProfile).click();
	    Thread.sleep(3000);
	    
	    By saveBtn=By.xpath("//input[@name='ctl00$ContentPlaceHolder1$ibtnSave']");	
	    driver.findElement(saveBtn).click();
	    Thread.sleep(2000);
	    
	    By closeBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnClose']");
	    driver.findElement(closeBtn).click();
  
	    driver.switchTo().defaultContent();
	    By addConsultation=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnAddVisitService']");
	    wait.until(ExpectedConditions.visibilityOfElementLocated(addConsultation));
	    Thread.sleep(1000);
	    
	    By addSurgery=By.xpath("//input[contains(@id,'_ibtnAddSurgeryService')]");
	    driver.findElement(addSurgery).click();
	    
	    wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindow1"));
	    Thread.sleep(3000);
	    
	    By departmentBox=By.xpath("//input[@id='radCmbDepartment_Input']");
	    driver.findElement(departmentBox).click();
	    Thread.sleep(1000);	
	    
	    By selectENT=By.xpath("//li[text()='ENT']");
	    driver.findElement(selectENT).click();
	    Thread.sleep(1000);
	    
	    By serviceBox=By.xpath("//input[@id='radCmbSurgeryServices_Input']");
	    driver.findElement(serviceBox).click();
	    Thread.sleep(1000);
	    
	    List<WebElement> serviceList=driver.findElements(By.xpath("//li[@class='rcbItem ']"));
	    serviceList.get(5).click();
	    Thread.sleep(1000);
	    
	    By addServicesBtn=By.xpath("//input[@id='btnAddServicetoGrid']");
	    driver.findElement(addServicesBtn).click();
	    Thread.sleep(1000);
	 //................................ O.T. Details.......................................................
	    
	    By OTRoomBox=By.xpath("//input[@id='radCmbOtRoom_Input']");
	    driver.findElement(OTRoomBox).click();
	    Thread.sleep(1000);
	    By selectOT=By.xpath("//li[text()='OT4']");
	    driver.findElement(selectOT).click();
	    Thread.sleep(1000);
	    
	    By OTEquipment=By.xpath("//input[@id='ddlOTEquipments_Input']");
	    driver.findElement(OTEquipment).click();
	    Thread.sleep(1000);
	    
	    By selectEquipment=By.xpath("//li[text()='Equipment Charges (EC-01) (test123)  (9572) (ASPL) ()']");
	    driver.findElement(selectEquipment).click();
	    Thread.sleep(1000);
	    
	    By anesthesiaType=By.xpath("//input[@id='rbAnesthesiaType_Input']");
	    driver.findElement(anesthesiaType).click();
	    Thread.sleep(1000);
	    
	    By selectAnesthesia=By.xpath("//li[contains(normalize-space(),'XYZ')]");
	    driver.findElement(selectAnesthesia).click();
	    Thread.sleep(1000);
	    
	    By anesthesiaChargesBox=By.xpath("//input[@id='radCmbAnaesthesia_Input']");
	    driver.findElement(anesthesiaChargesBox).click();
	    Thread.sleep(1000);
	    By checkBoxAnesthesia=By.xpath("(//input[@type='checkbox'])[6]");
	    driver.findElement(checkBoxAnesthesia).click();
	    Thread.sleep(1000);
	   driver.findElement(By.tagName("body")).click();
	   Thread.sleep(1000);
	   By calculateCharges=By.xpath("//input[@id='BtnCalculateCharges']");
	   driver.findElement(calculateCharges).click();
	   Thread.sleep(2000);
	   JavascriptExecutor js = (JavascriptExecutor) driver;

	   js.executeScript("window.scrollBy(0,500);");   // Scrolling down 500 pixels
	   Thread.sleep(1000);
	   
	   By resourceNameBox=By.xpath("//input[@value='--Select--']");
	   wait.until(ExpectedConditions.visibilityOfElementLocated(resourceNameBox));
	   Thread.sleep(1000);
	   driver.findElement(resourceNameBox).click();
	   
	    
	   By selectResourceName=By.xpath("//li[contains(normalize-space(),'Dr. DEVENDRA KUMAR JAIN (surgery)')]");
	   wait.until(ExpectedConditions.elementToBeClickable(selectResourceName));
	   Thread.sleep(500);
	   driver.findElement(selectResourceName).click();
	   Thread.sleep(3000);
	   
	   By OTChargesBox=By.xpath("(//input[contains(@id,'_txtServiceCharge')])[2]");
	   driver.findElement(OTChargesBox).clear();
	   Thread.sleep(1000);
	   Alert alert=driver.switchTo().alert();
	   alert.accept();
	   Thread.sleep(2000);
	   driver.findElement(OTChargesBox).sendKeys("100"); 
	   Thread.sleep(1000);
	   driver.findElement(OTChargesBox).sendKeys(Keys.TAB); 
	   Thread.sleep(1000);
	   js.executeScript("window.scrollBy(0,-500);");
	   Thread.sleep(2000);
	   
	   By saveBtnSurgery=By.xpath("//input[@id='btnProceed']");
	   driver.findElement(saveBtnSurgery).click();
	   Thread.sleep(2000);
	   
	   By roomRentNo=By.xpath("(//input[contains(@id,'_btnNo')])[2]");
	   driver.findElement(roomRentNo).click();
	   Thread.sleep(2000);
	   
	   By billPrepare= By.xpath("//a[contains(@id,'_lnkBillReady')]");
	   driver.findElement(billPrepare).click();
	   Thread.sleep(2000);
	   
	   By serviceActivity=By.xpath("//input[contains(@id,'_ibtnUnAcknowledgeservice')]");
	   driver.findElement(serviceActivity).click();
	   Thread.sleep(3000);
	   
	   By closeBtnService=By.xpath("//input[@id='btnClose']");
	   driver.findElement(closeBtnService).click();
	   	
	   
	   	
	    
	}	
	
	
	
}
