package tests_Registration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Appointment.A_Appointment_Login;
import pages_Appointment.Appointment_UHID_Page;
import pages_Billing.A_Billing_Login;
import pages_Billing.Advance_Collection_Page;
import pages_Billing.OP_Billing_Page;
import pages_Billing.Refund_Page;
import pages_Registration.A_Registration_Login;
import pages_Registration.New_Registration_Page;

public class New_Registration_Test extends BaseTest{					

	@Test
	public void newRegistration() throws InterruptedException {	
		
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
      for(int i=1;i<=5;i++) {
       New_Registration_Page rp=new New_Registration_Page(driver);
       rp.newRegistration();	
       Thread.sleep(1000);
       
      }
	}	
									
}							
						