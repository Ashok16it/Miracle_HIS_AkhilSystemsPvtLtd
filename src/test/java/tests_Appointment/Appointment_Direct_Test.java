package tests_Appointment;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;	
import pages_Appointment.A_Appointment_Login;
import pages_Appointment.Appointment_Direct_Page;
import pages_Appointment.Appointment_UHID_Page;

public class Appointment_Direct_Test extends BaseTest{	

	@Test
	public void TC_AppointmentDirect_Test() throws InterruptedException {
		
		A_Appointment_Login aal=new A_Appointment_Login(driver);
		aal.login_Appointment(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Appointment_Direct_Page adp=new Appointment_Direct_Page(driver);
       adp.appointment_Direct();
       		
	}	
	
}
