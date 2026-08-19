	package tests_Billing;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Appointment.A_Appointment_Login;
import pages_Appointment.Appointment_UHID_Page;
import pages_Billing.A_Billing_Login;
import pages_Billing.Advance_Collection_Page;
import pages_Billing.IP_Billing_Page;
import pages_Billing.OP_Billing_Page;
import pages_Registration.A_Registration_Login;
import pages_Registration.New_Registration_Page;
import pages_Ward_Management.A_Login_Ward.A_Login_WardManagement_Page;
import pages_Ward_Management.Ward_Details.Acknowledge_Patient_Page;
	
public class Z_combinedTesting extends BaseTest{	

	@Test(priority=1)			
	public void registration_of_Patient() throws InterruptedException {

			
			A_Registration_Login arl=new A_Registration_Login(driver);
			arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());

	       New_Registration_Page rp=new New_Registration_Page(driver);
	       rp.newRegistration();	
	      Thread.sleep(1000);	
	   
		}	
		@Test(priority=2)	
		public void appointment() throws InterruptedException {	
	      A_Appointment_Login aal=new A_Appointment_Login(driver);
	      aal.menu_Appointment();
	      Thread.sleep(2000);
	      Appointment_UHID_Page apage=new  Appointment_UHID_Page(driver)	;	
	      apage.appointmentWith_UHID();
	      	
		}	
		
	    @Test(priority=3)
	    public void advance_collection() throws InterruptedException {

	      A_Billing_Login abl=new A_Billing_Login(driver);
	      abl.menu_Billing();
	  	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	  	By billing= By.xpath("//a[contains(normalize-space(),'Billing')]");
	  	
	  	Advance_Collection_Page adcp=new Advance_Collection_Page(driver);
		adcp.fillTheForm();	
		
	    }
			
		@Test(priority=4)	
		public void op_Billing() throws InterruptedException {
			A_Billing_Login abl=new A_Billing_Login(driver);
			abl.menu_Billing();	
			
			OP_Billing_Page opbp=new OP_Billing_Page(driver);
			opbp.fillTheForm_OPBilling();
		}
		@Test(priority=5) 
		public void ip_Billing() throws InterruptedException {
			A_Billing_Login abl=new A_Billing_Login(driver);
			abl.menu_Billing();	
			IP_Billing_Page ipbp=new IP_Billing_Page(driver);
			ipbp.fillTheForm_IPBilling();
		}
	
	  @Test(priority=6) 
	  public void patient_Acknowledge_In_WardManagement() throws InterruptedException {
		  A_Login_WardManagement_Page lwm=new A_Login_WardManagement_Page(driver);
		  lwm.login_Management_From_Menu();
		  
		  Acknowledge_Patient_Page ap=new Acknowledge_Patient_Page(driver);
		  ap.executeTest_Acknowledge();
			
			
	  }
	
}
