package tests_Inventory.Inventory_IssueAndReceipt;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_IssueAndReceipt.A_Menubar_IssueN_Receipt;
import pages_Inventory.inventory_IssueAndReceipt.DepartmentIssue_Page;
import pages_Inventory.inventory_IssueAndReceipt.Department_Return_Page;
import pages_Inventory.inventory_IssueAndReceipt.Dept_IssueFromRequisitionPage;
import pages_Inventory.inventory____Login.P1_MiracleHIS;
@Listeners(Utilities.ListenerClass.class)
public class Z_Combined_Issue_And_Return extends BaseTest {

	@Test(priority=1)
	public void Department_issue() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		A_Menubar_IssueN_Receipt asdi=new A_Menubar_IssueN_Receipt(driver);
		asdi.department_Issue();
		DepartmentIssue_Page dip=new DepartmentIssue_Page(driver);
		dip.fillTheForm();
	}
	@Test(priority=2)
	public void dept_Issue_from_requisition() throws InterruptedException {
		Thread.sleep(1000);
		A_Menubar_IssueN_Receipt asdi=new A_Menubar_IssueN_Receipt(driver);
		asdi.department_issue_from_requisition();
		
		Dept_IssueFromRequisitionPage difr=new Dept_IssueFromRequisitionPage(driver);
		difr.fillForm();
	}
	@Test(priority=3)
	public void Department_Return() throws InterruptedException {
    Thread.sleep(1000);
	A_Menubar_IssueN_Receipt asdi=new A_Menubar_IssueN_Receipt(driver);
	asdi.department_Return();
	
	Department_Return_Page drp=new Department_Return_Page(driver);
	drp.fillTheForm();
	
}
}
