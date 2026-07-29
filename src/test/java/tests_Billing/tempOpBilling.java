package tests_Billing;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.A_Billing_Login;

public class tempOpBilling extends BaseTest{

	@Test
	public void tempraroryOpbilling() throws InterruptedException {
		A_Billing_Login abl=new A_Billing_Login(driver);
		abl.login_Billing(jsonData.get("userName").asText(),jsonData.get("password").asText());
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		Thread.sleep(2000);
		By opBillingHead = By.xpath("(//a[contains(normalize-space(),'OP Billing')])[2]");
		driver.findElement(opBillingHead).click();

		By UHIDLink = By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSearchPatient']");
		driver.findElement(UHIDLink).click();	

		driver.switchTo().frame("RadWindow1");// Frame 1.
		By selectLink = By.xpath("(//a[contains(normalize-space(),'Select')])[4]");	
		driver.findElement(selectLink).click();
		driver.switchTo().defaultContent();
		Thread.sleep(5000);
		
		By addInvestigation = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnAddInvService']");
		driver.findElement(addInvestigation).click();
		// Wait for page load
		wait.until(webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
				.equals("complete"));
		Thread.sleep(4000);
		// Switch to frame when it is available
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindow1")); // Frame1
		driver.findElement(By.xpath("//input[contains(@id,'_ddlDepartment_Input')]")).click();// Department Box
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[normalize-space()='ANESTHESIOLOGY']")).click();// Select Deptt.
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@id,'_ddlSubDepartment_Input')]")).click();// Sub-department.
		Thread.sleep(1000);
		driver.findElement(By.xpath("//li[contains(text(),'ANAESTHESIA PROCEDURES')]")).click();// Select sub-deptt
		Thread.sleep(1000);

		
			List<WebElement> investigationsLinks = driver.findElements(By.xpath("//a[contains(@id,'_ibtnAddToList')]"));
			System.out.println("Total Number Of Investigation Available is:" + investigationsLinks.size());
			investigationsLinks.get(3).click();
			Thread.sleep(3000);
		
		By proceed = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnSave']");
		driver.findElement(proceed).click();
		driver.switchTo().defaultContent();
		driver.findElement(By.xpath("//span[text()='Payment']")).click();// Payment sub-head
		Thread.sleep(3000);
		
		WebElement amountBox=driver.findElement(By.xpath("//input[contains(@id,'_txtAmount')]"));
		
		
       amountBox.clear();
       Thread.sleep(1000);
       amountBox.sendKeys("1000");
       Thread.sleep(2000);
       JavascriptExecutor js = (JavascriptExecutor)driver;
       js.executeScript("window.scrollBy(0, 500);");// Scrolling Down the Page
       Thread.sleep(1000);
       
       By receivedBox=By.xpath("//input[contains(@id,'_txtReceived')]");
       driver.findElement(receivedBox).clear();
       Thread.sleep(1000);
       driver.findElement(receivedBox).sendKeys("1000");
       Thread.sleep(2000);
       driver.findElement(By.xpath("//span[contains(text(),'Balance')]")).click();
       Thread.sleep(4000);
       By authorizedBy=By.xpath("//input[contains(@id,'_ddlAuthorizedBy_Input')]");
       driver.findElement(authorizedBy).click();
       Thread.sleep(1000);
       driver.findElement(By.xpath("(//li[contains(normalize-space(),'Mr. Admin')])[1]")).click();
       Thread.sleep(2000);
       
       By narration=By.xpath("//textarea[contains(@id,'_txtRemarks')]");
       driver.findElement(authorizedBy).sendKeys("Hi, This Is Ashok Kumar.");
       Thread.sleep(1000);
       Random random=new Random();
       By panNum=By.xpath("//input[contains(@id,'_txtPANno')]");
       driver.findElement(panNum).sendKeys("AKAK"+random.nextInt(11111,99999));
       Thread.sleep(2000);
       js.executeScript("window.scrollBy(0, -500);");
       Thread.sleep(2000);
       driver.findElement(By.xpath("//input[contains(@id,'_btnSaveConfirm')]"));
       Thread.sleep(3000);
       
       By password=By.xpath("//input[@id='txtPassword']");
       driver.findElement(password).sendKeys("1");
       Thread.sleep(1000);
       driver.findElement(By.xpath("//input[@id='btnSave']")).click();// Ok Btn Clicking.
       Thread.sleep(2000);
		
	}
	
	
}
