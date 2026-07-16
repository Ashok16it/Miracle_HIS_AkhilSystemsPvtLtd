package tests_ATD;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_ATD.A_ATD_Login;
import pages_ATD.Bed_Status_Page;
import pages_Billing.A_Billing_Login;

public class Bed_Status_Test extends BaseTest{

	@Test
	public void bedBooking() throws InterruptedException {
		A_ATD_Login atdp=new A_ATD_Login(driver);
		atdp.login_ATD(jsonData.get("userName").asText(),jsonData.get("password").asText());
	   
		Bed_Status_Page asp=new Bed_Status_Page(driver);
		asp.bedBooking();
		
	}			
}	
		