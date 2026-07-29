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

public class Appointment_Direct_Page {
	
	WebDriver driver;
	public Appointment_Direct_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void appointment_Direct() throws InterruptedException {
		Thread.sleep(1000);
		By appointmentNewHeading=By.xpath("//span[normalize-space()='Appointment New']");
		driver.findElement(appointmentNewHeading).click();
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		Thread.sleep(3000);

		String day = String.valueOf(LocalDate.now().plusDays(1).getDayOfMonth());
		// ............Making Dynamic X-Path..........................
		By selectDate = By.xpath("(//a[normalize-space()='" + day + "'])[2]");
		// By selectDate=By.xpath("//a[contains(text(),'10')]");
		driver.findElement(selectDate).click();
		Thread.sleep(4000);

		By specialisation = By.xpath("//input[contains(@id,'_ddlSpecilization_Input')]");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(specialisation)));
		Thread.sleep(1000);	
		driver.findElement(specialisation).click();

		By selectCardio = By.xpath("//li[contains(normalize-space(),'Cardiology - Interventional')]");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectCardio)));
		Thread.sleep(1000);
		driver.findElement(selectCardio).click();
		Random random = new Random();
		Thread.sleep(4000);

		Actions action = new Actions(driver);
		By selectTime = By.xpath("//div[contains(text(),'09:00 ')]");
		action.contextClick(driver.findElement(selectTime)).perform();
		Thread.sleep(2000);	

		WebElement selectNewAppointment = driver
				.findElement(By.xpath("(//a[contains(normalize-space(),'New Appointment')])[1]"));	
		wait.until(ExpectedConditions.elementToBeClickable(selectNewAppointment));
		selectNewAppointment.click();
		Thread.sleep(2000);
//..................................... Appointment Page........................................
		driver.switchTo().frame("RadWindowForNew");
		
		driver.findElement(By.xpath("//input[@id='dropTitle_Input']")).click();// Title Click
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//li[text()='Mr.']")).click();// Select Title.	
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='txtFName']")).sendKeys("Automation"+random.nextInt(1111, 9999));// Name
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@id='txtAgeYears']")).sendKeys("35");// Age Year
		driver.findElement(By.xpath("//input[@id='txtAgeMonths']")).sendKeys("5");// Age Month
		driver.findElement(By.xpath("//input[@id='txtAgeDays']")).sendKeys("7");// Age days
		Thread.sleep(4000);
		driver.findElement(By.xpath("//input[@id='txtMobile']")).sendKeys("54326"+random.nextInt(11111, 99999));// Mobile Number
		Thread.sleep(3000);
		driver.findElement(By.xpath("//textArea[@id='txtNote']")).sendKeys("Hi, This Is Ashok Kumar. ");// Note
		System.out.println();
		driver.findElement(By.xpath("//textArea[@id='txtNote']")).sendKeys("This Appointment has been Taken By Automation Script");//Note
	    Thread.sleep(2000);
		
		By appointmentType = By.xpath("//input[@id='ddlAppointmentSource_Input']");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		wait.until(ExpectedConditions.elementToBeClickable(appointmentType));

		WebElement element = driver.findElement(By.xpath("//input[@id='btnsave']"));
		js.executeScript("arguments[0].scrollIntoView(true);", element);
		Thread.sleep(2000);

		driver.findElement(appointmentType).click();
		Thread.sleep(2000);
		By selectRegular = By.xpath("//li[contains(text(),'Regular')]");	
		driver.findElement(selectRegular).click();
		Thread.sleep(2000);

		By makeAppintmentBtn = By.xpath("//input[@id='btnsave']");
		driver.findElement(makeAppintmentBtn).click();
		Thread.sleep(3000);
		By closeBt = By.xpath("//input[@id='btnclose']");
		driver.findElement(closeBt).click();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(3000);

		
		
		
	}
	
	
	
}
