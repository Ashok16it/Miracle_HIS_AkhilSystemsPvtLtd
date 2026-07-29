package tests_Appointment;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Appointment.A_Appointment_Login;	
import pages_Appointment.Appointment_UHID_Page;
import pages_Registration.A_Registration_Login;	
import pages_Registration.New_Registration_Page;	

public class Appointment_With_UHID_Test extends BaseTest {	
	
	@Test
	public void TC_Appointment_Test() throws InterruptedException {
		
		A_Appointment_Login aal=new A_Appointment_Login(driver);
		aal.login_Appointment(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Appointment_UHID_Page ap=new Appointment_UHID_Page(driver);
       ap.appointmentWith_UHID();
       
	}	
						
			
				
}		
			