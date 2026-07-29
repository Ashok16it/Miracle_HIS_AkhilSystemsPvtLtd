package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.A_login_Inventory;
import pages_Inventory.Z_inventory.B6_Patient_issueAndreturn;
import pages_Inventory.Z_inventory.P_B6_OP_Return;
import pages_Inventory.Z_inventory.P_B6_OP_Sale;

public class TC_INV_021_OPD_Drug_Return extends BaseTest{

	@Test
	public void returnDrugForOP_Patient() throws InterruptedException {
		A_login_Inventory alogin=new A_login_Inventory(driver);
		alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
		System.out.println("Login completed");
		alogin.selectInventory();
		alogin.selectPreferedStore("OP Pharmacy");
		
		B6_Patient_issueAndreturn pinr=new B6_Patient_issueAndreturn(driver);
		pinr.OP_Return();
		
		P_B6_OP_Return opr=new P_B6_OP_Return(driver);	
		opr.opdDrugReturn();
	}
}
