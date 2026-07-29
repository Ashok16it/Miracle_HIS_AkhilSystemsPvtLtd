package tests_Registration;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.Staff_Registration_Page;

public class Staff_Registration_Test extends BaseTest{
	@Test
	public void staffRegistration_Test() throws InterruptedException {
		
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());

       Staff_Registration_Page rsp=new Staff_Registration_Page(driver);
       rsp.fillTheForm();
      Thread.sleep(1000);
    
}
}									