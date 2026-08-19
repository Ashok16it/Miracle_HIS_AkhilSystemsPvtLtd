package tests_Billing.Advance_Collections_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.A_Billing_Login;
import pages_Billing.Advance_Collection_Page;
import pages_Billing.Refund_Page;

public class W_Advanve_Refund_Test extends BaseTest {

	@Test
	public void executeBillingTest() throws InterruptedException {
	A_Billing_Login abl=new A_Billing_Login(driver);
	abl.login_Billing(jsonData.get("userName").asText(),jsonData.get("password").asText());

	Advance_Collection_Page adcp=new Advance_Collection_Page(driver);
	adcp.fillTheForm();	
	//......................... Refund....................
	Refund_Page refP=new Refund_Page(driver);
	refP.fillTheForm();	
 }
}								