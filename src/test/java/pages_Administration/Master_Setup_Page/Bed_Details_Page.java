	package pages_Administration.Master_Setup_Page;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Bed_Details_Page {

	WebDriver driver;
public Bed_Details_Page(WebDriver driver){
	this.driver=driver;
	}	
public void create_New_Bed() throws InterruptedException{
	Thread.sleep(2000);
	System.out.println("Driver reached to Master Setup menu ");
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(15));
	By masterSetup=By.xpath("//span[contains(normalize-space(),'Master Setup')]");
	wait.until(ExpectedConditions.elementToBeClickable(masterSetup));
	Thread.sleep(1000);
	Actions action=new Actions(driver);
	action.moveToElement(driver.findElement(masterSetup)).perform();
	Thread.sleep(1000);
		
	By bedDtails=By.xpath("//span[contains(normalize-space(),'Bed Details')]");
	driver.findElement(bedDtails).click();
		
	for(int i=0;i<=5;i++) {
	By wardName=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlwardname_Input']");
	wait.until(ExpectedConditions.visibilityOfElementLocated(wardName));	
	driver.findElement(wardName).click();
	Thread.sleep(1000);
	By selectWard=By.xpath("//li[contains(normalize-space(),'Automation_Created_Ward')]");
	driver.findElement(selectWard).click();
	Thread.sleep(1000);
	By wardStation =By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlWardStation_Input']");
	driver.findElement(wardStation).click();
	Thread.sleep(1000);
	By selectStation=By.xpath("//li[text()='AK_Automatio']");
	driver.findElement(selectStation).click();
	Thread.sleep(1000);
	By bedCategory=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlBedcategory_Input']");
	driver.findElement(bedCategory).click();
	Thread.sleep(1000);
	By selectBedCategory =By.xpath("//li[text()='DELUXE']");
	driver.findElement(selectBedCategory).click();
	Thread.sleep(1000);
	
	Random random=new Random();	
	int num=random.nextInt(100,999);
	By bedNumber=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtBedno']");
	driver.findElement(bedNumber).sendKeys("AK_AutoX"+String.valueOf(num));
	Thread.sleep(1000);
	By reservationFor=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlReservationfor_Input']");
	driver.findElement(reservationFor).click();
	Thread.sleep(1000);
	By selectMF=By.xpath("//li[text()='Male & Female']");
	driver.findElement(selectMF).click();
	Thread.sleep(2000);
	By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnsave']");
	driver.findElement(saveBtn).click();
    Thread.sleep(4000);
	
}}
	
	
	
}
