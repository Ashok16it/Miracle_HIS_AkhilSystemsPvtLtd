package tests_Registration;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Registration.A_Registration_Login;
import pages_Registration.Diagonostic_Only_Regist_Page;
import pages_Registration.Internation_Regist_page;
import pages_Registration.New_Born_Regist_Page;
import pages_Registration.New_Registration_Page;
import pages_Registration.Staff_Dependent_Regist_Page;
import pages_Registration.Staff_Registration_Page;	

@Listeners(Utilities.ListenerClass.class)
public class Z_Combined_Registration_Test extends BaseTest{


	@Test(priority=1)
	public void newRegistration() throws InterruptedException {	
		
		A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
       
       New_Registration_Page rp=new New_Registration_Page(driver);
       rp.newRegistration();	
       Thread.sleep(1000);
	}
			
	@Test(priority=2)		
	public void newBorn_registration() throws InterruptedException {
		
		New_Born_Regist_Page nbr=new New_Born_Regist_Page(driver);
		nbr.newBornForm();
		
	}

	@Test(priority=3)
	public void international_Registration_Test() throws InterruptedException {
		Internation_Regist_page irp=new Internation_Regist_page(driver);
		irp.international_Registration();
	}	
	@Test(priority=4)
	public void diagonostic_Registration_Test() throws InterruptedException {
		
        Diagonostic_Only_Regist_Page dorp=new Diagonostic_Only_Regist_Page(driver);
        dorp.diagonostic_only_Registration();
	}	
	@Test(priority=5)
	public void staffRegistration_Test() throws InterruptedException {
		
       Staff_Registration_Page rsp=new Staff_Registration_Page(driver);
       rsp.fillTheForm();
      Thread.sleep(1000);		
}
	@Test(priority=6)
	public void executeTest() throws InterruptedException {
	
       Staff_Dependent_Regist_Page sdrp=new Staff_Dependent_Regist_Page(driver);
       sdrp.staff_Dependent_Registration();
       Thread.sleep(1000);
    
}
	
	
	}
