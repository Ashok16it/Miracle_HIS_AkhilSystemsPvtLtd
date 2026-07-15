package tests_Inventory.Inventory_Purchase;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Purchsae.A_MenuBar_Purchase;
import pages_Inventory.inventory_Purchsae.GRN_Against_PO_Page;
import pages_Inventory.inventory_Purchsae.GRN_Direct_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class GRN_Against_PO_Test extends BaseTest {

	@Test
	public void executeTheTest_GRNAgaistPO() throws InterruptedException {
		
	P1_MiracleHIS login=new P1_MiracleHIS(driver);
	login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
				
	A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
	pr.GRN_GoodReceiptNotes();
			
   GRN_Against_PO_Page gapp=new GRN_Against_PO_Page(driver);
   gapp.fillTheForm_GRNAgainstPO();
			
			
	}
	
		
	
}
