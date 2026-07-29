package tests_Registration;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.Internation_Regist_page;

public class International_Regist_Test extends BaseTest {
	
	@Test
	public void international_Registration_Test() throws InterruptedException {
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		Internation_Regist_page irp=new Internation_Regist_page(driver);
		irp.international_Registration();
	}	
	
				
}			
		