package tests_Inventory.Inventory_Patient_issueN_Return;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Issue_To_CreatePrescription_For_Ward_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;
import pages_Inventory.inventory____Login.P2_DashboardPage;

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
