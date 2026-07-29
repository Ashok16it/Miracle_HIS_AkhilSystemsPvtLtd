package tests_Inventory.Patient_issueN_Return_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Login__Inventory.P2_DashboardPage;
import pages_Inventory.Patient_IssueN_Return_Page.IPD_Issue_To_CreatePrescription_For_Ward_Page;

public class IPD_Issue_To_CreatePrescription_For_Ward_Test extends BaseTest{

	@Test
	public void executeTest() throws InterruptedException {
		
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.loginOnly(jsonData.get("userName").asText(),jsonData.get("password").asText());
	
		P2_DashboardPage db=new P2_DashboardPage(driver);
		db.WardManagement();
	//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
		IPD_Issue_To_CreatePrescription_For_Ward_Page ipdw=new IPD_Issue_To_CreatePrescription_For_Ward_Page(driver);
		ipdw.get_Prescription_For_IP();	
	}
	
}
