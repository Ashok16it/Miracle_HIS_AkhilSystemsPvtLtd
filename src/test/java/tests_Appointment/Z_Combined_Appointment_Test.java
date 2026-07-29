package tests_Appointment;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Appointment.A_Appointment_Login;
import pages_Appointment.Appointment_Direct_Page;
import pages_Appointment.Appointment_UHID_Page;

@Listeners(Utilities.ListenerClass.class)

public class Z_Combined_Appointment_Test extends BaseTest{ 	

	@Test(priority=1)
	public void TC_AppointmentDirect_Test() throws InterruptedException {
		
		A_Appointment_Login aal=new A_Appointment_Login(driver);
		aal.login_Appointment(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Appointment_Direct_Page adp=new Appointment_Direct_Page(driver);
       adp.appointment_Direct();
       		
	}	
	@Test(priority=2)
	public void TC_Appointment_Test() throws InterruptedException {
		
       Appointment_UHID_Page ap=new Appointment_UHID_Page(driver);
       ap.appointmentWith_UHID();
       
	}	
	
}
