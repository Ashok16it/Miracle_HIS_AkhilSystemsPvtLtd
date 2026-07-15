package tests_Inventory.Inventory_IssueAndReceipt;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_IssueAndReceipt.A_Menubar_IssueN_Receipt;
import pages_Inventory.inventory_IssueAndReceipt.DepartmentIssue_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class DepartmentIssue_Test extends BaseTest {

	@Test
	public void checkDepartmentIssue() throws InterruptedException {
		
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		A_Menubar_IssueN_Receipt asdi=new A_Menubar_IssueN_Receipt(driver);
		asdi.department_Issue();
		DepartmentIssue_Page dip=new DepartmentIssue_Page(driver);
		dip.fillTheForm();
	}
}
