package tests_Billing.Master_Activity_Tests;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;	
import pages_Billing.A_Billing_Login;
import pages_Billing.OP_Billing_Page;
import pages_Billing.Master_Activity_Page.Settlement_Outstanding_Amount_Page;

public class Settlement_Of_Outstanding_Test extends BaseTest{		
	
	@Test
	public void outstaning_Amount_Settlement() throws InterruptedException {
		A_Billing_Login abl=new A_Billing_Login(driver);
		abl.login_Billing(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		for(int i=1; i<=5;i++) {
		Settlement_Outstanding_Amount_Page soa=new Settlement_Outstanding_Amount_Page(driver);
		soa.settlementOfOutstanding_Amount();
	}}
}
		