package pages_Registration;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import pages_Appointment.Appointment_Page;

public class Registration_Page {

	WebDriver driver;	
	
	public Registration_Page(WebDriver driver) {	
		this.driver=driver;	
	}
public void newRegistration() throws InterruptedException {
	Thread.sleep(2000);
	By firstName=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtFname']");
	Random random=new Random();
	driver.findElement(firstName).sendKeys("AK ByAutomation"+random.nextInt(99999));Thread.sleep(500);
	
	By mobileNum=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPMobile']");
	driver.findElement(mobileNum).sendKeys("12345"+random.nextInt(10000, 99999));	
	//driver.findElement(mobileNum).sendKeys("12345"+random.nextInt(99999));
	Thread.sleep(1000);
	
	By address=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtLAddress1']");
	driver.findElement(address).sendKeys("Connaught Place, New Delhi");
	Thread.sleep(1000);
	
	By identityTypeBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_dropIdentityType_Input']");
	driver.findElement(identityTypeBox).click();
	Thread.sleep(1000);
	By identitySelect=By.xpath("//li[contains(normalize-space(),'LICENSE NO')]");
	driver.findElement(identitySelect).click();
	Thread.sleep(3000);
    String idNum=String.valueOf(random.nextInt(20000,99999));	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));	
	
	By identityNum=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIdentityNumber']");
	//wait.until(ExpectedConditions.elementToBeClickable(identityNum));
	driver.findElement(identityNum).sendKeys(idNum);
	Thread.sleep(3000);	
	
	WebElement pan = driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtPANno"));	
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
	Thread.sleep(2000);
	 
	 By areaBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlCityArea_Input']");	
	 driver.findElement(areaBox).click();
     Thread.sleep(1000);
	 
	 By selectArea=By.xpath("(//li[contains(normalize-space(),'New Delhi')])[1]"); 
	 driver.findElement(selectArea).click();
	  Thread.sleep(1000);
//.............................Date Of Birth.....................
	
	
	//By dobBox=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_dtpDateOfBirth_dateInput_display']");
	//driver.findElement(dobBox).clear();
    Thread.sleep(2000);
	
	//By dateOfBirth = By.xpath("//a[@id='ctl00_ContentPlaceHolder1_dtpDateOfBirth_popupButton']");
	//driver.findElement(dateOfBirth).click();

	
	//By clickYear=By.xpath("//td[@id='ctl00_ContentPlaceHolder1_dtpDateOfBirth_calendar_Title']");
	//driver.findElement(clickYear).click();
	
	//By backArrow=By.xpath("(//a[contains(text(),'<<')])[1]");
	//driver.findElement(backArrow).click();
	//driver.findElement(backArrow).click();
		
	  //By selectYear=By.xpath("//a[contains(text(),'2002')]");
	 // driver.findElement(selectYear).click();
	  
	 // Thread.sleep(2000);
	  //By selectMonth=By.xpath("//a[contains(text(),'Mar')]");
	 // driver.findElement(selectMonth).click(); Thread.sleep(1500); 
	 // By selectDate=By.xpath("(//a[contains(text(),'12')])[1]");
	 //driver.findElement(selectDate).click(); Thread.sleep(1500);
	 
	 
	
	 // To  scroll Down The Page.......................
    WebElement vipNarration = driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_chkVIP']"));
    js.executeScript("arguments[0].scrollIntoView(true);", vipNarration);
	Thread.sleep(1000);
	vipNarration.click();
	Thread.sleep(2000);
	WebElement handleWithCare=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ChkHWC']"));
	handleWithCare.click();	
	Thread.sleep(2000);
	
	// to scroll back to top.........................................		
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
	//By printBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnprint']");
	//driver.findElement(printBtn).click();
	//Thread.sleep(3000);
	
	By cancelBtn=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnCancel']");
	driver.findElement(cancelBtn).click();	
	//...................... For Appointment ................. Ditrectly
	By appointment= By.xpath("//a[@id='ctl00_ContentPlaceHolder1_btnAppointment']");
	//driver.findElement(appointment).click();
	//Thread.sleep(2000);
   // driver.switchTo().frame("RadWindowForNew");
	//............................................................	
	
}
	
}
