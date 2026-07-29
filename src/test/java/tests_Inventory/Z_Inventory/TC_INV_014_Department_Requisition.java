package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.A_login_Inventory;
import pages_Inventory.Z_inventory.B7_RequisitionAndApproval;
import pages_Inventory.Z_inventory.P_B7_DepartmentRequisition;	

public class TC_INV_014_Department_Requisition extends BaseTest{

	@Test
	public void validateInterDepartentRequisition() throws InterruptedException {
		A_login_Inventory alogin=new A_login_Inventory(driver);
		alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
		System.out.println("Login completed");
		alogin.selectInventory();
		alogin.selectStore();
		
		B7_RequisitionAndApproval rna=new B7_RequisitionAndApproval(driver);
		rna.Dept_Requisition();
		P_B7_DepartmentRequisition dr=new P_B7_DepartmentRequisition(driver);
		dr.departmentIndentForm();
	}
}
	