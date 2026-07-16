package pages_Billing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
		Thread.sleep(6000);
		By addInvestigation=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnAddInvService']");		
		driver.findElement(addInvestigation).click();
			
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Wait for page load
        wait.until(webDriver ->((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));

        // Switch to frame when it is available
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindow1"));   
        By lipidProfile=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvfaveroite_ctl13_ibtnAddToList']");
        wait.until(ExpectedConditions.elementToBeClickable(lipidProfile));
        Thread.sleep(2000);
		driver.findElement(lipidProfile).click();
		Thread.sleep(3000);
		By bloodGlucoseFasting=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_gvfaveroite_ctl04_ibtnAddToList']");		
		driver.findElement(bloodGlucoseFasting).click();	
		Thread.sleep(2000);
		//Alert alert=driver.switchTo().alert();	
		//alert.accept();	
		Thread.sleep(2000);
		By proceed= By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnSave']");
		driver.findElement(proceed).click();
		driver.switchTo().defaultContent();
//....................Back To OP Invoice Page..................
		 wait.until(webDriver ->((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
		 Thread.sleep(3000);
		 By payment=By.xpath("//span[text()='Payment']");
		driver.findElement(payment).click();
		wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//th[text()='Mode']")));	
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");   // Scroll down 500 pixels
		Thread.sleep(2000);
		
		By AuthorisedByBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlAuthorizedBy_Input']");
		driver.findElement(AuthorisedByBox).click();
		Thread.sleep(1000);
		By authorisedSelect=By.xpath("(//li[contains(normalize-space(),'Mr. Admin')])[1]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(authorisedSelect));
		driver.findElement(AuthorisedByBox).click();
		Thread.sleep(1000);
		By textArea=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemarks']");
		driver.findElement(AuthorisedByBox).sendKeys("Hi, This Is Ashok Kumar");
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0, -500);");   // Scroll down 500 pixels
		Thread.sleep(1000);
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveConfirm']");
		driver.findElement(saveBtn).click();
	}
		
}
