package tests_Billing;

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

public class Z_combinedTesting extends BaseTest{	

	@Test(priority=1)
	public void registration_of_Patient() throws InterruptedException {

			
			A_Registration_Login arl=new A_Registration_Login(driver);
			arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());

	       Registration_Page rp=new Registration_Page(driver);
	       rp.newRegistration();	
	      Thread.sleep(1000);
	   
		}
		@Test(priority=2)
		public void appointment() throws InterruptedException {
	      A_Appointment_Login aal=new A_Appointment_Login(driver);
	      aal.menu_Appointment();
	      Thread.sleep(2000);
	      Appointment_Page apage=new  Appointment_Page(driver)	;	
	      apage.fix_The_Date();
	      
		}
		
	    @Test(priority=3)
	    public void advance_collection() throws InterruptedException {

	      A_Billing_Login abl=new A_Billing_Login(driver);
	      abl.menu_Billing();
	  	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	  	By billing= By.xpath("//a[contains(normalize-space(),'Billing')]");
	  	
	  	Advance_Collection_Page adcp=new Advance_Collection_Page(driver);
		adcp.fillTheForm();	
		
	    }
			
		@Test(priority=4)	
		public void op_Billing() throws InterruptedException {
			A_Billing_Login abl=new A_Billing_Login(driver);
			abl.menu_Billing();	
			
			OP_Billing_Page opbp=new OP_Billing_Page(driver);
			opbp.fillTheForm_OPBilling();
		}
									
	
	
	
}
