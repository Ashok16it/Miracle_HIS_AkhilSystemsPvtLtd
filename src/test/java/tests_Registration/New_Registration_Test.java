package tests_Registration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Appointment.A_Appointment_Login;
import pages_Appointment.Appointment_Page;
import pages_Billing.A_Billing_Login;
import pages_Billing.Advance_Collection_Page;
import pages_Billing.OP_Billing_Page;
import pages_Billing.Refund_Page;
import pages_Registration.A_Registration_Login;
import pages_Registration.Registration_Page;

public class New_Registration_Test extends BaseTest{			

	@Test
	public void newRegistration() throws InterruptedException {
		
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Registration_Page rp=new Registration_Page(driver);
       rp.newRegistration();
      Thread.sleep(1000);
    //.......... ................  Appointment Booking after registration........................  
      A_Appointment_Login aal=new A_Appointment_Login(driver);
      aal.menu_Appointment();	
      Thread.sleep(2000);
      Appointment_Page apage=new  Appointment_Page(driver)	;	
      apage.fix_The_Date();
     // ............................ advance Collection............................

      A_Billing_Login abl=new A_Billing_Login(driver);
      abl.menu_Billing();
  	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
  	By billing= By.xpath("//a[contains(normalize-space(),'Billing')]");
  	
  	Advance_Collection_Page adcp=new Advance_Collection_Page(driver);
	adcp.fillTheForm();	
	//......................... Refund....................
	Refund_Page refP=new Refund_Page(driver);
	refP.fillTheForm();
//...............................OP Billing..........................
		driver.findElement(menuBtn).click();
		Thread.sleep(500);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(billing)));
		driver.findElement(billing).click();
		Thread.sleep(500);
		
        OP_Billing_Page opbp=new OP_Billing_Page(driver);
		opbp.fillTheForm_OPBilling();   
	} 			
		
								
}				
	