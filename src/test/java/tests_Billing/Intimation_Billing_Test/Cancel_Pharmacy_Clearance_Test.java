package tests_Billing.Intimation_Billing_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.A_Billing_Login;
import pages_Billing.Intimation_Billing_Page.A_Intimation_Menu_Page;
import pages_Billing.Intimation_Billing_Page.Update_Status_Page;

public class Cancel_Pharmacy_Clearance_Test extends BaseTest{

	@Test
	public void fileReceive_Billing() throws InterruptedException {
		A_Billing_Login abl=new A_Billing_Login(driver);
		abl.login_Billing(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		A_Intimation_Menu_Page imp=new A_Intimation_Menu_Page(driver);
		imp.enterThePage();
		
		Update_Status_Page usp=new Update_Status_Page(driver);
		usp.cancel_Pharmacy_Clearance();
        
	}
	
}
	