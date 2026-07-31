package pages_Registration;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class Internation_Regist_page {

	WebDriver driver;
	public Internation_Regist_page(WebDriver driver) {	
		this.driver=driver;
	}		
	
	public void international_Registration() throws InterruptedException {
		Thread.sleep(2000);	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));	
		By demographic=By.xpath("//span[text()='Demographics']");
		driver.findElement(demographic).click();
		
		WebElement registrationArrow=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@id,'_ddlRegistrationType_Arrow')]")));
		registrationArrow.click();
		Thread.sleep(1000);
		By internationalHeading = By.xpath("//li[text()='International']");
		driver.findElement(internationalHeading).click();	
		Thread.sleep(5000);
			
		By firstName=By.xpath("//input[contains(@id,'_txtFname')]");
		wait.until(ExpectedConditions.elementToBeClickable(firstName));
		Thread.sleep(1000);
		Random random=new Random();
		driver.findElement(firstName).sendKeys("AK Automation"+random.nextInt(99999));Thread.sleep(500);	
		Thread.sleep(3000);
		
		By DOB=By.xpath("//a[contains(@id,'_dtpDateOfBirth_popupButton')]");
		driver.findElement(DOB).click();
		Thread.sleep(1000);
		By yearClick=By.xpath("//td[contains(@id,'dtpDateOfBirth_calendar_Title')]");
		driver.findElement(yearClick).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[contains(text(),'2022')]")).click();// Selected Year 2022;
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='rcMView_OK']")).click();// OK Button
		Thread.sleep(1000);
		
		String day = String.valueOf(LocalDate.now().plusDays(1).getDayOfMonth());
		// ............Making Dynamic X-Path..........................
		By selectDate = By.xpath("(//a[contains(normalize-space(),'"+day+"')])[1]");
		driver.findElement(selectDate).click();
		Thread.sleep(6000);
		
		By mobileNum=By.xpath("//input[contains(@id,'_txtPMobile')]");
		driver.findElement(mobileNum).sendKeys("12345"+random.nextInt(10000, 99999));			
		Thread.sleep(1000);
		
		By address=By.xpath("//textarea[contains(@id,'_txtLAddress1')]");
		driver.findElement(address).sendKeys("Outside India");
		Thread.sleep(2000);
		
		By whatsappNumBox=By.xpath("//input[contains(@id,'_chkwhatsapp')]");	
		driver.findElement(whatsappNumBox).click();
		Thread.sleep(3000);
		
		By countryArrow=By.xpath("//a[contains(@id,'_dropLCountry_Arrow')]");
		driver.findElement(countryArrow).click();Thread.sleep(1000);
		
		By selectCountry=By.xpath("(//li[text()='Italy '])[1]");
		driver.findElement(selectCountry).click();
		Thread.sleep(2000);
		
		By statesBox=By.xpath("//input[contains(@id,'_dropLState_Input')]");
		driver.findElement(statesBox).click();
		Thread.sleep(1000);
		By selectState=By.xpath("(//li[text()='Abruzzi'])[1]");
		driver.findElement(selectState).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'_dropLDistrict_Input')]")).click();// District Box
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[contains(@class,'rcbItem ')])[1]")).click();//Selecting District
		Thread.sleep(2000);
		
		By city=By.xpath("//input[contains(@id,'_dropLCity_Input')]");
		driver.findElement(city).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Chieti'])[1]")).click();// Selcting City
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'_ddlCityArea_Input')]")).click();// Area Box
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//li[text()='Bomba'])[1]")).click();// Selecting Area
		Thread.sleep(1000);
		
		//driver.findElement(By.xpath("//input[contains(@id,'_txtLPin')]")).sendKeys("345426");// PinCode
		Thread.sleep(1000);
		
		By nationalityBox=By.xpath("//input[contains(@id,'_dropNationality_Input')]");
		driver.findElement(nationalityBox).click();
		driver.findElement(nationalityBox).sendKeys("ital");
		Thread.sleep(1000);
		By selectNationalaity=By.xpath("(//li[contains(normalize-space(),'Ital')])[1]");	
		driver.findElement(selectNationalaity).click();
		Thread.sleep(1000);
		By identityTypeArrow=By.xpath("//a[contains(@id,'_dropIdentityType_Arrow')]");
		driver.findElement(identityTypeArrow).click();
		Thread.sleep(1000);
		By selectPassport=By.xpath("//li[text()='PASSPORT']");
		driver.findElement(selectPassport).click();
		Thread.sleep(1000);
		By identity=By.xpath("//input[contains(@id,'_txtIdentityNumber')]");
		driver.findElement(identity).sendKeys("AK"+random.nextInt(1000, 9999));
		Thread.sleep(1000);
		By visaNum=By.xpath("//input[contains(@id,'_txtVisaNo')]");
		driver.findElement(visaNum).sendKeys("AKAK"+random.nextInt(10000, 99999));
		Thread.sleep(1000);
		By expiryDate=By.xpath("//span[contains(@id,'_rdvisaExpiryDate_dateInput_display')]");
		driver.findElement(expiryDate).click();
		Thread.sleep(1000);
		By calenderArrow=By.xpath("//a[contains(@id,'_rdvisaExpiryDate_calendar_FNN')]");
		driver.findElement(calenderArrow).click();
		driver.findElement(calenderArrow).click();
		Thread.sleep(1000);	
		driver.findElement(calenderArrow).click();
		driver.findElement(calenderArrow).click();	
		Thread.sleep(1000);
		By selectDat=By.xpath("(//a[text()='14'])[1]");
		driver.findElement(selectDat).click();Thread.sleep(1000);
			
		WebElement pan = driver.findElement(By.xpath("//input[contains(@id,'_txtPANno')]"));	
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String panValue = "ABCDE" + random.nextInt(9999) + "F";
		js.executeScript(
		    "arguments[0].value='" + panValue + "';" +
		    "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
		    "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
		    pan);	
		//...........................................................................	

		js.executeScript("arguments[0].value='ABCDE1234F';", pan);
	    Thread.sleep(1000);
	    pan.sendKeys(Keys.TAB);
		Thread.sleep(3000);
		 
	//.............................................................................
		
		 // To  scroll Down The Page.......................
	    WebElement vipNarration = driver.findElement(By.xpath("//input[contains(@id,'_chkVIP')]"));
	    js.executeScript("arguments[0].scrollIntoView(true);", vipNarration);
		Thread.sleep(1000);
		vipNarration.click();
		Thread.sleep(2000);
		WebElement handleWithCare=driver.findElement(By.xpath("//input[contains(@id,'_ChkHWC')]"));
		handleWithCare.click();	
		Thread.sleep(2000);
		
		By hcf=By.xpath("//input[contains(@id,'_ddlHealthCareFacilitator_Input')]");
		driver.findElement(hcf).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[text()='Silver']")).click();// Selecting Falicitator
		Thread.sleep(2000);
		
		// ...............Custom Field .........................................		
		
		By customBtn=By.xpath("//span[text()='Custom Fields']");
		driver.findElement(customBtn).click();
		
		WebElement idBox=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[contains(@id,'_txtT')])[1]")));
		Thread.sleep(1000);
		idBox.sendKeys("AKAK"+random.nextInt(10000, 99999));
		Thread.sleep(2000);
		WebElement fileName=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[contains(@id,'_txtT')])[2]")));
		fileName.sendKeys("Automation Tester");
		
		By vehicleNum=By.xpath("//input[contains(@id,'_txtN')]");
		driver.findElement(vehicleNum).sendKeys("DL"+random.nextInt(22222,99999));
		
		//......................................................
		WebElement saveBtn=  driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']"));
		js.executeScript("arguments[0].scrollIntoView(true);", saveBtn);
		
		Thread.sleep(2000);
		saveBtn.click();
		Thread.sleep(2000);
		
		String savedText=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
		System.out.println(savedText);
		SoftAssert softAssert=new SoftAssert();
		softAssert.assertTrue(savedText.contains("Saved"));
		System.out.println("Thank You");
		Thread.sleep(3000);
		By printBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnprint']");
		driver.findElement(printBtn).click();
		Thread.sleep(5000);
		By closePrint=By.xpath("//a[@title='Close']");
		driver.findElement(closePrint).click();
		Thread.sleep(1000);
		
		By cancelBtn=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnCancel']");
		driver.findElement(cancelBtn).click();	
		//...................... The  End of Registration Page........................................
		
		
	}
	
}	
