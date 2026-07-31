package tests_Registration;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.Diagonostic_Only_Regist_Page;
import pages_Registration.Internation_Regist_page;

public class Diagonostic_Only_Regg_Test extends BaseTest{

	@Test
	public void diagonostic_Registration_Test() throws InterruptedException {
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
        Diagonostic_Only_Regist_Page dorp=new Diagonostic_Only_Regist_Page(driver);
        dorp.diagonostic_only_Registration();
	}	
	
		
}
					