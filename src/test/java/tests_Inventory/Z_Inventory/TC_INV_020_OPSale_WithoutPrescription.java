package tests_Inventory.Z_Inventory;	

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.A_login_Inventory;
import pages_Inventory.Z_inventory.B6_Patient_issueAndreturn;
import pages_Inventory.Z_inventory.P_B6_OP_Sale;
import pages_Inventory.Z_inventory.P_OPSale_forAll;

public class TC_INV_020_OPSale_WithoutPrescription extends BaseTest{

	@Test
	public void saleDrugForOP_Patient_WithoutPrescription() throws InterruptedException {
		A_login_Inventory alogin=new A_login_Inventory(driver);
		alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
		System.out.println("Login completed");
		alogin.selectInventory();
		alogin.selectPreferedStore("OP Pharmacy");
		
		B6_Patient_issueAndreturn pinr=new B6_Patient_issueAndreturn(driver);
		pinr.OP_sale();
		Thread.sleep(1000);
		
		P_OPSale_forAll opsa=new P_OPSale_forAll(driver);
		opsa.OPDSale_WithoutPrescription();
		
	}
	
}
