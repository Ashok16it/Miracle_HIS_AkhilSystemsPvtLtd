package tests_Inventory.Requisition_And_Approval_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Requisition_And_Approval_Page.A_Menubar_RequistionAndApproval;
import pages_Inventory.Requisition_And_Approval_Page.Department_Requisition_Page;
import pages_Inventory.Requisition_And_Approval_Page.PO_Requisition_Page;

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
