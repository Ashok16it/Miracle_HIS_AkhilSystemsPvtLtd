package tests_Inventory.Inventory_Purchase;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Purchsae.A_MenuBar_Purchase;
import pages_Inventory.inventory_Purchsae.Purchase_Order_Page;
import pages_Inventory.inventory_Purchsae.Supplier_Return_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class Supplier_Return_Test extends BaseTest {

	
	@Test
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.SupplierReturn();
		
	   Supplier_Return_Page srp=new Supplier_Return_Page(driver);
	   srp.supplierReturnForm();
	}
}	
