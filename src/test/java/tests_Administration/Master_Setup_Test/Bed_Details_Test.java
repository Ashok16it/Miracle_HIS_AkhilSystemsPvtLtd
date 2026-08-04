package tests_Administration.Master_Setup_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Administration.Administration_Login.A_Administration_Login;
import pages_Administration.Master_Setup_Page.Bed_Details_Page;
import pages_Appointment.A_Appointment_Login;
import pages_Appointment.Appointment_UHID_Page;

public class Bed_Details_Test extends BaseTest{

	@Test
	public void create_Bed_Test() throws InterruptedException {
		
       A_Administration_Login admlog=new A_Administration_Login(driver);
       admlog.login_Administration(jsonData.get("userName").asText(),jsonData.get("password").asText());
        
       Bed_Details_Page bedp=new Bed_Details_Page(driver);
       bedp.create_New_Bed();
	}
	
}
			