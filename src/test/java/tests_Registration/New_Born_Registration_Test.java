package tests_Registration;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.New_Born_Regist_Page;

public class New_Born_Registration_Test extends BaseTest {

	@Test
	public void newBorn_registration() throws InterruptedException {
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		New_Born_Regist_Page nbr=new New_Born_Regist_Page(driver);
		nbr.newBornForm();
		
	}
	
	
}
