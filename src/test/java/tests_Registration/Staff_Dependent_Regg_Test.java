package tests_Registration;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.Staff_Dependent_Regist_Page;
import pages_Registration.Staff_Registration_Page;

public class Staff_Dependent_Regg_Test extends BaseTest{

	@Test
	public void executeTest() throws InterruptedException {
		
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Staff_Dependent_Regist_Page sdrp=new Staff_Dependent_Regist_Page(driver);
       sdrp.staff_Dependent_Registration();
       Thread.sleep(1000);
    
}
	
	
			
}
	