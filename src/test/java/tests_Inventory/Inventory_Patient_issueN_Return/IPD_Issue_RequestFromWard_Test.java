package tests_Inventory.Inventory_Patient_issueN_Return;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Patient_IssueN_Return.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Issue_RequestFromWard_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class IPD_Issue_RequestFromWard_Test extends BaseTest {

	@Test
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		Thread.sleep(1000);
		
		A_Menubar_Patient_IssueN_Return pinr=new  A_Menubar_Patient_IssueN_Return(driver);
		pinr.IPD_Issue();
		
		IPD_Issue_RequestFromWard_Page rfw=new IPD_Issue_RequestFromWard_Page(driver);
		rfw.fillForm();
	}
	
}
	