package pages_Appointment;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Appointment_UHID_Page {

	WebDriver driver;

	public Appointment_UHID_Page(WebDriver driver) {
		this.driver = driver;	
	}

	public void appointmentWith_UHID() throws InterruptedException {
		Thread.sleep(1000);
		By appointmentNewHeading=By.xpath("//span[normalize-space()='Appointment New']");
		driver.findElement(appointmentNewHeading).click();
		Thread.sleep(3000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	
		String day = String.valueOf(LocalDate.now().plusDays(2).getDayOfMonth());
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
		driver.switchTo().frame("RadWindowForNew"); // 1
		By uhidLink = By.xpath("//a[@id='lbtnSearchPatient']");
		wait.until(ExpectedConditions.elementToBeClickable(uhidLink));
		driver.findElement(uhidLink).click();
	
        driver.switchTo().frame("RadWindowForNew");// 2
		List<WebElement> selectLink=driver.findElements(By.xpath("//a[contains(@id,'_IbtnSelect')]"));
		wait.until(ExpectedConditions.visibilityOfAllElements(selectLink));
		Thread.sleep(1000);
		System.out.println("Total Number Of Patients available for selecting :"+selectLink.size());
		selectLink.get(0).click();
		driver.switchTo().parentFrame();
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
		driver.switchTo().defaultContent();
	    Thread.sleep(2000);

		
		
		
		
	}	
}
