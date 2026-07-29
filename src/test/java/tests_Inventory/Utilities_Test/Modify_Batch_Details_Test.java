package tests_Inventory.Utilities_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.IssueAndReceipt_Page.A_Menubar_IssueN_Receipt;
import pages_Inventory.IssueAndReceipt_Page.DepartmentIssue_Page;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Utility_Page.A_MenuBar_Utility_Page;
import pages_Inventory.Utility_Page.Modify_Batch_Details_Page;

public class Modify_Batch_Details_Test extends BaseTest {

	@Test
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		A_MenuBar_Utility_Page amup=new A_MenuBar_Utility_Page(driver);
	    amup.modify_Batch_Details();
		
	    Modify_Batch_Details_Page mbdp=new Modify_Batch_Details_Page(driver);
		mbdp.fillTheForm();
	}
		
	
	
}
