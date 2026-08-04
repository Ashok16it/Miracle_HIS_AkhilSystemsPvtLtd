package tests_Billing;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.Advance_Collection_Page;
import pages_Billing.Refund_Page;
import pages_Registration.A_Registration_Login;
import pages_Registration.New_Registration_Page;

public class W_Registration_Advance_Refund_Test extends BaseTest {

	@Test
	public void registrationAdvanceRefund() throws InterruptedException {
	// Registering New Patient...................
	A_Registration_Login arl=new A_Registration_Login(driver);
	arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
   New_Registration_Page rp=new New_Registration_Page(driver);
   rp.newRegistration();	
   Thread.sleep(1000); 
   //.................... Collecting Advance ...........................
	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	By billing= By.xpath("//a[contains(normalize-space(),'Billing')]");
	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
    driver.findElement(menuBtn).click();
   
	Thread.sleep(500);
	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(billing)));
	driver.findElement(billing).click();
	Thread.sleep(2000);
	//.....................................
   
   Advance_Collection_Page adcp=new Advance_Collection_Page(driver);
	adcp.fillTheForm();	
   //......................... Refund....................	
	Refund_Page refP=new Refund_Page(driver);
	refP.fillTheForm();			
	
}	
}