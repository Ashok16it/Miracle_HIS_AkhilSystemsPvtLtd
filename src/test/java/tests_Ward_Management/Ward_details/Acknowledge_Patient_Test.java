package tests_Ward_Management.Ward_details;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Ward_Management.A_Login_Ward.A_Login_WardManagement_Page;
import pages_Ward_Management.Ward_Details.A_Open_WardDetails;
import pages_Ward_Management.Ward_Details.Acknowledge_Patient_Page;

public class Acknowledge_Patient_Test extends BaseTest {
 
	@Test
	public void acknowledgePatient() throws InterruptedException {
		A_Login_WardManagement_Page lwmt=new A_Login_WardManagement_Page(driver);
		lwmt.login_wardManagement(jsonData.get("userName").asText(),jsonData.get("password").asText());
	
		A_Open_WardDetails owd=new A_Open_WardDetails(driver);
		owd.acknowledgePatient();
		
		Acknowledge_Patient_Page app=new Acknowledge_Patient_Page(driver);
		app.executeTest_Acknowledge();
		
		
		
	}
		
	
}
