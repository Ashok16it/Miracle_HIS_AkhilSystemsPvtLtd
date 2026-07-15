package tests_Inventory.Inventory_IssueAndReceipt;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_IssueAndReceipt.A_Menubar_IssueN_Receipt;
import pages_Inventory.inventory_IssueAndReceipt.Department_Return_Page;
import pages_Inventory.inventory_IssueAndReceipt.Dept_IssueFromRequisitionPage;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class Deptt_Return_Test extends BaseTest {

	@Test
	public void executeTest() throws InterruptedException {
	
	P1_MiracleHIS login=new P1_MiracleHIS(driver);
	login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
	
	A_Menubar_IssueN_Receipt asdi=new A_Menubar_IssueN_Receipt(driver);
	asdi.department_Return();
	
	Department_Return_Page drp=new Department_Return_Page(driver);
	drp.fillTheForm();
	
}
}