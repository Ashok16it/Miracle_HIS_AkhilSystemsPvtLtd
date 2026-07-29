package pages_Registration;

import java.sql.Date;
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
import org.testng.asserts.SoftAssert;

public class New_Born_Regist_Page {
	WebDriver driver;

	public New_Born_Regist_Page(WebDriver driver) {	
		this.driver = driver;
	}

	public void newBornForm() throws InterruptedException {
		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));	
		By demographic = By.xpath("//span[text()='Demographics']");
		driver.findElement(demographic).click();
		
		WebElement registrationArrow=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@id,'_ddlRegistrationType_Arrow')]")));
		registrationArrow.click();
		
		By newBornHeading = By.xpath("//li[text()='New Born']");	
		driver.findElement(newBornHeading).click();
      
		By motherUHID=By.xpath("//a[contains(normalize-space(),'Mother UHID')]");
		driver.findElement(motherUHID).click();
		
		driver.switchTo().frame("RadWindowForNew");
		List<WebElement> selectLinks=driver.findElements(By.xpath("//a[contains(normalize-space(),'Select')]"));
		wait.until(ExpectedConditions.visibilityOfAllElements(selectLinks));
		selectLinks.get(1).click();
		driver.switchTo().defaultContent();
		Thread.sleep(6000);
		Random random=new Random();	
		By mobileNum=By.xpath("//input[contains(@id,'_txtPMobile')]");
		driver.findElement(mobileNum).sendKeys("12345"+random.nextInt(10000, 99999));		
		Thread.sleep(1000);
		
		By whatsappNumBox=By.xpath("//input[contains(@id,'_chkwhatsapp')]");	
		driver.findElement(whatsappNumBox).click();
		Thread.sleep(3000);


		WebElement pan = driver.findElement(By.xpath("//input[contains(@id,'_txtPANno')]"));	
		JavascriptExecutor js = (JavascriptExecutor) driver;
		String panValue = "ABCDE" + random.nextInt(9999) + "F";
		js.executeScript(
		    "arguments[0].value='" + panValue + "';" +
		    "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
		    "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
		    pan);	

		js.executeScript("arguments[0].value='ABCDE1234F';", pan);
	    Thread.sleep(1000);
	    pan.sendKeys(Keys.TAB);
		Thread.sleep(3000);
	//.......................................................................
		By deliveryType=By.xpath("//a[contains(@id,'_ddlDeliveryType_Arrow')]");
		driver.findElement(deliveryType).click();
		Thread.sleep(500);
		By selectElective=By.xpath("//li[contains(normalize-space(),'Elective LSCS')]");
		driver.findElement(selectElective).click();Thread.sleep(1000);
		
		
		By deliveryTimeClock=By.xpath("//a[contains(@id,'_dtpDeliveryDateTime_timePopupLink')]");
		driver.findElement(deliveryTimeClock).click();Thread.sleep(1000);

		By selectTime=By.xpath("//a[contains(normalize-space(),'7:00 AM')]");
		driver.findElement(selectTime).click();
		Thread.sleep(2000);
		
		By weight=By.xpath("//input[contains(@id,'_txtWeight')]");
		driver.findElement(weight).click();
		driver.findElement(weight).sendKeys("3");Thread.sleep(3000);
		
		By height=By.xpath("//input[contains(@id,'_txtHeight')]");
		driver.findElement(height).sendKeys("30");Thread.sleep(1000);
	//............................................................................................
		// To  scroll Down The Page.......................
	    WebElement vipNarration = driver.findElement(By.xpath("//input[contains(@id,'_chkVIP')]"));
	    js.executeScript("arguments[0].scrollIntoView(true);", vipNarration);
		Thread.sleep(1000);
		vipNarration.click();
		Thread.sleep(2000);
		WebElement handleWithCare=driver.findElement(By.xpath("//input[contains(@id,'_ChkHWC')]"));
		handleWithCare.click();	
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










