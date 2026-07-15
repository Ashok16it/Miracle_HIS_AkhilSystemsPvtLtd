package tests_Inventory.Inventory_Requisition_And_Approval;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Requisition_And_Approval.A_Menubar_RequistionAndApproval;
import pages_Inventory.inventory_Requisition_And_Approval.Department_Requisition_Page;
import pages_Inventory.inventory_Requisition_And_Approval.PO_Requisition_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class Department_Requisition_Test extends BaseTest{

	@Test
	public void executeTheTest() throws InterruptedException {
	 P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_Menubar_RequistionAndApproval port=new A_Menubar_RequistionAndApproval(driver);
		port.Dept_Requisition();
		Thread.sleep(1000);
		Department_Requisition_Page drp=new Department_Requisition_Page(driver);
		drp.fillUpTheForm();
	
	}
}
