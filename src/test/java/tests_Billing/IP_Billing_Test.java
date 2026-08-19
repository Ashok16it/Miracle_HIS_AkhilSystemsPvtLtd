package tests_Billing;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.A_Billing_Login;
import pages_Billing.IP_Billing_Page;
import pages_Billing.OP_Billing_Page;

public class IP_Billing_Test extends BaseTest{
	
	@Test
	public void executeTest() throws InterruptedException {
		A_Billing_Login abl=new A_Billing_Login(driver);
		abl.login_Billing(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		IP_Billing_Page ipbp=new IP_Billing_Page(driver);
		ipbp.fillTheForm_IPBilling();
  }
}
						