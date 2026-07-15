package tests_Inventory.Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory.A_login_Inventory;
import pages_Inventory.inventory.B6_Patient_issueAndreturn;
import pages_Inventory.inventory.P_B6_OP_Sale;
import pages_Inventory.inventory.P_OPSale_forAll;

public class TC_INV_020_OPSaleWithPrescription extends BaseTest {

	@Test
	public void opdSaleWithPrescrioption() throws InterruptedException {
		
			A_login_Inventory alogin=new A_login_Inventory(driver);
			alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
			System.out.println("Login completed");
			alogin.selectEMR();
			
			P_OPSale_forAll opsp=new P_OPSale_forAll(driver);
			opsp.OPDSaleWithPrescription();
		}	
	}

				