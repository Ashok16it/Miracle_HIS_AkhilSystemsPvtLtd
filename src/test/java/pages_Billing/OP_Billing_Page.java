package pages_Billing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OP_Billing_Page {

	WebDriver driver;
	public OP_Billing_Page(WebDriver driver) {
		this.driver=driver;
	}
	
	public void fillTheForm_OPBilling() throws InterruptedException {
		Thread.sleep(2000);
		By opBillingHead=By.xpath("(//a[contains(normalize-space(),'OP Billing')])[2]");
		driver.findElement(opBillingHead).click();
			
		By UHIDLink=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSearchPatient']");
		driver.findElement(UHIDLink).click();
		
		driver.switchTo().frame("RadWindow1");
		By selectLink=By.xpath("(//a[contains(normalize-space(),'Select')])[1]");
		driver.findElement(selectLink).click();
		driver.switchTo().defaultContent();
	//.......................... Adding Services.............................
		
		By addInvestigation=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnAddInvService']");		
		driver.findElement(addInvestigation).click();
		Thread.sleep(2000);
		driver.switchTo().frame("RadWindow1");
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		By bloodGlucoseFasting=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvfaveroite_ctl04_ibtnAddToList']");
		wait.until(ExpectedConditions.visibilityOfElementLocated(bloodGlucoseFasting));
		driver.findElement(bloodGlucoseFasting).click();
		Thread.sleep(2000);
		By lipidProfile=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvfaveroite_ctl13_ibtnAddToList']");
		driver.findElement(lipidProfile).click();
		Thread.sleep(2000);
		By CITYBrain=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvfaveroite_ctl07_ibtnAddToList']");
		driver.findElement(CITYBrain).click();
		Thread.sleep(2000);
		By proceed= By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnSave']");
		driver.findElement(proceed).click();
		driver.switchTo().defaultContent();
		
		
		
	}
	
}
