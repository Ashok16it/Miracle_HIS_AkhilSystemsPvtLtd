package tests_Inventory.IssueAndReceipt_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.IssueAndReceipt_Page.A_Menubar_IssueN_Receipt;
import pages_Inventory.IssueAndReceipt_Page.DepartmentIssue_Page;
import pages_Inventory.IssueAndReceipt_Page.Dept_IssueFromRequisitionPage;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;

public class Deptt_Issue_From_Requisition_Test extends BaseTest {

	@Test
	public void dept_Issue_from_requisition() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		A_Menubar_IssueN_Receipt asdi=new A_Menubar_IssueN_Receipt(driver);
		asdi.department_issue_from_requisition();
		
		Dept_IssueFromRequisitionPage difr=new Dept_IssueFromRequisitionPage(driver);
		difr.fillForm();
	}
}
