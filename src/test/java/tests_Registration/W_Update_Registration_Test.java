package tests_Registration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.Internation_Regist_page;
import pages_Registration.W_Update_Registration_Page;

public class W_Update_Registration_Test extends BaseTest{
	
 @Test
 public void updateRegistrtion() throws InterruptedException {
	 A_Registration_Login arl=new A_Registration_Login(driver);
	arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
	W_Update_Registration_Page urp=new W_Update_Registration_Page(driver);
	urp.updateRegistration();
	 
 }
 
}
					