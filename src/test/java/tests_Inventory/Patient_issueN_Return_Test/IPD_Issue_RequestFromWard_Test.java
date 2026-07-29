package tests_Inventory.Patient_issueN_Return_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Patient_IssueN_Return_Page.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.Patient_IssueN_Return_Page.IPD_Issue_RequestFromWard_Page;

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
	