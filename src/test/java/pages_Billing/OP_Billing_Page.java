package pages_Billing;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OP_Billing_Page {

	WebDriver driver;

	public OP_Billing_Page(WebDriver driver) {
		this.driver = driver;
	}

	public void fillTheForm_OPBilling() throws InterruptedException {
		Thread.sleep(2000);
		By opBillingHead = By.xpath("(//a[contains(normalize-space(),'OP Billing')])[2]");
		driver.findElement(opBillingHead).click();
		Thread.sleep(2000);
		
		By UHIDLink = By.xpath("//a[contains(@id,'_lbtnSearchPatient')]");	
		driver.findElement(UHIDLink).click();

		driver.switchTo().frame("RadWindow1");// Frame 1.	
		By selectLink = By.xpath("(//a[contains(normalize-space(),'Select')])[1]");
		driver.findElement(selectLink).click();
		driver.switchTo().defaultContent(); // Default Frame
		// .......................... Adding Services.............................
		Thread.sleep(4000);
		By patientName = By.xpath("//span[contains(@id,'_patientQV_lbl_PatientName')]");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20)); // Waiting to get input fetched from
																				// system.
		wait.until(d -> !d.findElement(patientName).getText().trim().isEmpty());
		Thread.sleep(1000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;

		// .............................ADD Investigations  ...........
		By addInvestigation = By.xpath("//input[contains(@id,'_ibtnAddInvService')]");
		driver.findElement(addInvestigation).click();
		// Wait for page load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		Thread.sleep(4000);	
		// Switch to frame when it is available
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindow1")); // Frame1
		
		try {
		//.....................InvestigationAddition Through Search...................
		 for(int i=3;i<=5;i++) {
		  driver.findElement(By.xpath("//input[contains(@id,'_ddlService_Input')]")).sendKeys("%%%");//Service Box
		  Thread.sleep(3000);
		
		  List<WebElement> servicesList=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
		  servicesList.get(i).click();
		  Thread.sleep(2000);
		  driver.findElement(By.xpath("//input[contains(@id,'_cmdAddtoGrid')]")).click();//Add Btn.
		  Thread.sleep(4000);
		 }
			/*
			 * // investigation Addition direct............................
			 * driver.findElement(By.xpath("//input[contains(@id,'_ddlDepartment_Input')]"))
			 * .click();// Department Box Thread.sleep(1000);
			 * driver.findElement(By.xpath("//li[normalize-space()='ANESTHESIOLOGY']")).
			 * click();// Select Deptt. Thread.sleep(2000); driver.findElement(By.xpath(
			 * "//input[contains(@id,'_ddlSubDepartment_Input')]")).click();//
			 * Sub-department. Thread.sleep(1000);
			 * driver.findElement(By.xpath("//li[contains(text(),'ANAESTHESIA PROCEDURES')]"
			 * )).click();// Select sub-deptt Thread.sleep(1000);
			 * 
			 * for (int i = 3; i <= 4; i++) { List<WebElement> investigationsLinks =
			 * driver.findElements(By.xpath("//a[contains(@id,'_ibtnAddToList')]"));
			 * System.out.println("Total Number Of Investigation Available is:" +
			 * investigationsLinks.size()); investigationsLinks.get(i).click();
			 * Thread.sleep(3000); }	
			 */
	
		//...................................
		By proceed = By.xpath("//input[contains(@id,'_ibtnSave')]");
		driver.findElement(proceed).click();
		
//....................Back To OP Invoice Page..................
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		Thread.sleep(5000);
//................... Add Doctor consultations Visit.........................	
		}
		finally {
			Thread.sleep(3000);
		 driver.switchTo().defaultContent();
		  driver.findElement(By.xpath("//input[contains(@id,'_ibtnAddVisitService')]")).click(); // Add consultation // Button
		}  
		  wait.until(webDriver -> ((JavascriptExecutor)
		  webDriver).executeScript("return document.readyState") .equals("complete"));
		  Thread.sleep(3000); driver.switchTo().frame("RadWindow1");
		 
		  try {
		  driver.findElement(By.xpath("//input[contains(@id,'cmbDoctor_Input')]")).click();// Provide Box 
		  Thread.sleep(1000);
		  
		  driver.findElement(By.xpath("(//li[contains(text(),'Dr. Anamika')])[1]")).click();// select // Doctor 
		  Thread.sleep(2000);
		  
		  driver.findElement(By.xpath("//input[contains(@id,'btnAddDoctor')]")).click();// AddToGrid button. 	
		  Thread.sleep(4000);
		  driver.findElement(By.xpath("//input[@id='ibtnSave']")).click();// Proceed Button.
		  driver.switchTo().defaultContent(); Thread.sleep(5000) ;
		  }
		  finally {
//................... Add surgery..............................
		  
		By addSurgery = By.xpath("//input[contains(@id,'_ibtnAddSurgeryService')]");	
		driver.findElement(addSurgery).click();
		Thread.sleep(3000);
		  }
//.......................surgery Page.................................
		try {
		driver.switchTo().frame("RadWindow1");
		By departmentBox = By.xpath("//input[@id='radCmbDepartment_Input']");
		driver.findElement(departmentBox).click();
		Thread.sleep(1000);

		By selectENT = By.xpath("//li[text()='ENT']");
		driver.findElement(selectENT).click();
		Thread.sleep(2000);

		By serviceBox = By.xpath("//input[@id='radCmbSurgeryServices_Input']");
		driver.findElement(serviceBox).click();
		Thread.sleep(1000);
		List<WebElement> serviceList = driver.findElements(By.xpath("//li[@class='rcbItem ']"));
		serviceList.get(3).click();
		Thread.sleep(2000);

		By addServicesBtn = By.xpath("//input[@id='btnAddServicetoGrid']");
		driver.findElement(addServicesBtn).click();
		Thread.sleep(2000);
		// ................................ O.T.
		// Details.......................................................

		By OTRoomBox = By.xpath("//input[@id='radCmbOtRoom_Input']");
		driver.findElement(OTRoomBox).click();
		Thread.sleep(1000);
		By selectOT = By.xpath("//li[text()='OT4']");
		driver.findElement(selectOT).click();
		Thread.sleep(1000);

		By anesthesiaType = By.xpath("//input[@id='rbAnesthesiaType_Input']");
		driver.findElement(anesthesiaType).click();
		Thread.sleep(1000);

		By selectAnesthesia = By.xpath("//li[contains(normalize-space(),'XYZ')]");
		driver.findElement(selectAnesthesia).click();
		Thread.sleep(1000);

		By anesthesiaChargesBox = By.xpath("//input[@id='radCmbAnaesthesia_Input']");
		driver.findElement(anesthesiaChargesBox).click();
		Thread.sleep(2000);
		By checkBoxAnesthesia = By.xpath("(//input[@type='checkbox'])[6]");
		driver.findElement(checkBoxAnesthesia).click();
		Thread.sleep(1000);
		driver.findElement(By.tagName("body")).click();	
		Thread.sleep(2000);
		By calculateCharges = By.xpath("//input[@id='BtnCalculateCharges']");
		driver.findElement(calculateCharges).click();
		Thread.sleep(2000);
		

		js.executeScript("window.scrollBy(0,500);"); // Scrolling down 500 pixels
		Thread.sleep(1000);

		By resourceNameBox = By.xpath("(//input[@value='--Select--'])[1]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(resourceNameBox));
		Thread.sleep(1000);
		driver.findElement(resourceNameBox).click();
		Thread.sleep(1000);
		By selectResourceName = By.xpath("//li[contains(normalize-space(),'Dr. DOCTOR5378 (Urology)')]");
		driver.findElement(selectResourceName).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[contains(@id,'_ibtnDelete')])[4]")).click();// delete Element
		Thread.sleep(3000);

		js.executeScript("window.scrollBy(0,-500);");
		Thread.sleep(2000);

		By saveBtnSurgery = By.xpath("//input[@id='btnProceed']");
		driver.findElement(saveBtnSurgery).click();
		}
		finally {
//.............................Apply Discount...................................	
		driver.switchTo().defaultContent(); // Default Frame
		By addDiscountIcon = By.xpath("//input[contains(@id,'_ibtnAddDisc')]");// Add Discount
		wait.until(ExpectedConditions.elementToBeClickable(addDiscountIcon));
		Thread.sleep(5000);
		driver.findElement(addDiscountIcon).click();
		Thread.sleep(3000);
		}
		
		driver.switchTo().frame("RadWindow1"); // Frame Changed
		driver.findElement(By.xpath("//input[@id='ddlAuthorisedBy_Input']")).click();// Authorized By
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[normalize-space()='Admin (1)']")).click();// select Admin
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'ddlreasoninvoicediscount_Input')]")).click();// Reason Box
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[normalize-space()='Order by MOU']")).click();// select Reason
		Thread.sleep(2000);

		// List<WebElement> selectForDiscount =
		// driver.findElements(By.xpath("//input[contains(@id,'_chkCollectionSelectCheckBox')]"));
		// selectForDiscount.get(3).click();

		driver.findElement(By.xpath("(//input[contains(@id,'_chkCollectionSelectCheckBox')])[1]")).click();// CheckBox
		Thread.sleep(100);
		By discountPercentage = By.xpath("//input[contains(@id,'txtDiscountPercentage')]");
		driver.findElement(discountPercentage).click();
		Thread.sleep(1000);
		driver.findElement(discountPercentage).sendKeys("5");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'btnApply')]")).click();// Apply Discount.
		Thread.sleep(2000);

		driver.findElement(By.xpath("//input[contains(@id,'btnProceed')]")).click();// Proceed Btn
		driver.switchTo().defaultContent();// Swiched to default

//...................................Payment Sub-Heading ....................................			
		Thread.sleep(3000);

		driver.findElement(By.xpath("//span[text()='Payment']")).click();// Payment sub-head
		Thread.sleep(4000);

		/*
		 * WebElement amountBox =
		 * driver.findElement(By.xpath("//input[contains(@id,'_txtAmount')]"));
		 * amountBox.clear(); Thread.sleep(4000); amountBox.sendKeys("1000");
		 * amountBox.sendKeys(Keys.TAB);
		 * 
		 * Thread.sleep(5000);
		 */
		js.executeScript("window.scrollBy(0, 500);");// Scrolling Down the Page
		
		
		/*
		 * By receivedBox = By.xpath("//input[contains(@id,'_txtReceived')]");
		 * driver.findElement(receivedBox).clear(); Thread.sleep(1000);
		 * driver.findElement(receivedBox).sendKeys("1000");
		 * driver.findElement(receivedBox).sendKeys(Keys.TAB);
		 */
		Thread.sleep(4000);
		By authorizedBy = By.xpath("//input[contains(@id,'_ddlAuthorizedBy_Input')]");
		driver.findElement(authorizedBy).click();
		driver.findElement(authorizedBy).sendKeys("Anami");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[contains(normalize-space(),'Dr. Anamika')]")).click();
		Thread.sleep(2000);

		By narration = By.xpath("//textarea[contains(@id,'_txtRemarks')]");
		driver.findElement(narration).sendKeys("Hi, This Is Ashok Kumar.");
		Thread.sleep(1000);
		Random random = new Random();
		By panNum = By.xpath("//input[contains(@id,'_txtPANno')]");
		driver.findElement(panNum).sendKeys("AKAK" + random.nextInt(11111, 99999));
		Thread.sleep(3000);
		
		WebElement saveBtn=driver.findElement(By.xpath("//input[contains(@id,'_btnSaveConfirm')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", saveBtn);
		Thread.sleep(2000);
		saveBtn.click();	
		Thread.sleep(3000);
        
		driver.switchTo().frame("RadWindow1");
		By password = By.xpath("//input[@id='txtPassword']");
		driver.findElement(password).sendKeys("1");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='btnSave']")).click();// Ok Btn Clicking.
		Thread.sleep(2000);

	}
}
