package tests_Inventory.Inventory_Utilities;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_IssueAndReceipt.A_Menubar_IssueN_Receipt;
import pages_Inventory.inventory_IssueAndReceipt.DepartmentIssue_Page;
import pages_Inventory.inventory_Utility.A_MenuBar_Utility_Page;
import pages_Inventory.inventory_Utility.Modify_Batch_Details_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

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
