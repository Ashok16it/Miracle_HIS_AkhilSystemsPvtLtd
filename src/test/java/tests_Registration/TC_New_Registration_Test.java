package tests_Registration;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Appointment.Appointment_Page;
import pages_Registration.A_Registration_Login;
import pages_Registration.Registration_Page;

public class TC_New_Registration_Test extends BaseTest{			

	@Test
	public void newRegistration() throws InterruptedException {
		
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Registration_Page rp=new Registration_Page(driver);
       rp.newRegistration();
      Thread.sleep(1000);
    //.......... ................  Appointment Booking after registration........................  
   
      Appointment_Page apage=new  Appointment_Page(driver)	;
      apage.fix_The_Date();
	} 			
		
								
}				
	