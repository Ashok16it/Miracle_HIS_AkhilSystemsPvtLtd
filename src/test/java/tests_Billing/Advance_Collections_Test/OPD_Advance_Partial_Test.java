package tests_Billing.Advance_Collections_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.A_Billing_Login;
import pages_Billing.Advance_Collection_Page;
import pages_Billing.Refund_Page;
import pages_Billing.Advance_Collection.OPD_Advance_Partial_Page;
import pages_Billing.Advance_Collection.OPD_Original_Advance_Partial_Page;

public class OPD_Advance_Partial_Test extends BaseTest {

	@Test
	public void advanceThroughDifferentModes() throws InterruptedException {
	A_Billing_Login abl=new A_Billing_Login(driver);
	abl.login_Billing(jsonData.get("userName").asText(),jsonData.get("password").asText());
   
	OPD_Advance_Partial_Page opdap=new OPD_Advance_Partial_Page(driver);
    opdap.advanceThroughDifferentMode();
 }	
}	
				