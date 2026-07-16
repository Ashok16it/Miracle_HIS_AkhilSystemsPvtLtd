package pages_Appointment;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Appointment_Page {

	WebDriver driver;
	public Appointment_Page(WebDriver driver) {
		this.driver=driver;
	}	
	
	public void fix_The_Date() throws InterruptedException {	
	//By increaseMonthArrow=By.xpath("//a[contains(text(),'>')]");	
	//driver.findElement(increaseMonthArrow).click();	
	Thread.sleep(1000);
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));	
	Thread.sleep(3000);
	//String oldMonth=driver.findElement(By.xpath("(//td[contains(@align,'center')])[1]")).getText();
	//By calenderArrow=By.xpath("//a[@title='Go to the next month']");
	//driver.findElement(calenderArrow).click();	
	//Thread.sleep(2000);
	//driver.findElement(calenderArrow).click();	
	//Thread.sleep(1000);
	//wait.until(d -> !d.findElement(By.xpath("(//td[contains(@align,'center')])[1]")).getText().equals(oldMonth));
	
	String day = String.valueOf(LocalDate.now().plusDays(2).getDayOfMonth());
	//............Making Dynamic X-Path..........................
	By selectDate = By.xpath("//a[normalize-space()='" + day + "']");
	//By selectDate=By.xpath("//a[contains(text(),'10')]");
	driver.findElement(selectDate).click();
	Thread.sleep(4000);	
	
	By specialisation=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSpecilization_Input']");
	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(specialisation)));
	Thread.sleep(1000);
	driver.findElement(specialisation).click();
	
	By selectCardio=By.xpath("//li[contains(normalize-space(),'Cardiology - EP')]");
	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectCardio)));
	Thread.sleep(1000);
	driver.findElement(selectCardio).click();
	Random random = new Random();	
	
	//By doctor=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_RadLstDoctor_Input']");
	//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(doctor)));
	//Thread.sleep(1000);
	//driver.findElement(doctor).click();
	
	//By checkBox=By.xpath("//input[@class='rcbCheckAllItemsCheckBox']");
	//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(checkBox)));
	//driver.findElement(checkBox).click();
   //	Thread.sleep(2000);	
	
	//By selectDoctor= By.xpath("//input[@class='rcbCheckBox']");
	//driver.findElement(selectDoctor).click();	
	//By searchBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnRefresh']");
	//driver.findElement(searchBtn).click();		
	Thread.sleep(3000);
	
	Actions action=new Actions(driver);
	By selectTime=By.xpath("//div[contains(text(),'09:00 ')]");
	action.contextClick(driver.findElement(selectTime)).perform();
	Thread.sleep(2000);
	WebElement selectNewAppointment=driver.findElement(By.xpath("(//a[contains(normalize-space(),'New Appointment')])[1]"));
	wait.until(ExpectedConditions.elementToBeClickable(selectNewAppointment));
    selectNewAppointment.click();
    driver.switchTo().defaultContent();
	Thread.sleep(7000);
	
//..................................... Appointment Page........................................
	driver.switchTo().frame("RadWindowForNew");
	By uhidLink=By.xpath("//a[@id='lbtnSearchPatient']");
	
	driver.findElement(uhidLink).click();		
	driver.switchTo().defaultContent();	
	Thread.sleep(2000);
	
	 wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindowForNew")); // Applied Wait for frame to appear
    driver.switchTo().frame("RadWindowForNew");
	WebElement selectLink=driver.findElement(By.xpath("(//a[contains(normalize-space(),'Select')])[1]"));
	                                                    
	wait.until(ExpectedConditions.elementToBeClickable(selectLink));
	selectLink.click();
  //  List<WebElement> selectLink=driver.findElements(By.xpath("//a[contains(normalize-space(),'Select')]"));
   // wait.until(ExpectedConditions.visibilityOfAllElements(selectLink));
    Thread.sleep(500);	
   // selectLink.get(0).click();  
	driver.switchTo().defaultContent();
	Thread.sleep(3000);	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	driver.switchTo().frame("RadWindowForNew");
	WebElement element=driver.findElement(By.xpath("//input[@id='btnsave']"));
	js.executeScript("arguments[0].scrollIntoView(true);", element);		
	Thread.sleep(2000);
	By appointmentType=By.xpath("//input[@id='ddlAppointmentSource_Input']");
	driver.findElement(appointmentType).click();
	Thread.sleep(2000);
	By selectRegular=By.xpath("//li[contains(text(),'Regular')]");
	driver.findElement(selectRegular).click();
	Thread.sleep(2000);
	
	By makeAppintmentBtn=By.xpath("//input[@id='btnsave']");
	driver.findElement(makeAppintmentBtn).click();
	Thread.sleep(3000);
	By closeBt=By.xpath("//input[@id='btnclose']");
	driver.findElement(closeBt).click();
	Thread.sleep(2000);
	driver.switchTo().defaultContent();
	Thread.sleep(3000);
	
	
	}
	}
	

