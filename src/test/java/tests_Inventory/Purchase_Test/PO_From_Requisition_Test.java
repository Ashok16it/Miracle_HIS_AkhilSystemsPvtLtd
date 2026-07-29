package tests_Inventory.Purchase_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Purchsae_Page.A_MenuBar_Purchase;
import pages_Inventory.Purchsae_Page.PO_From_Requisition_Page;
import pages_Inventory.Purchsae_Page.Purchase_Order_Page;

public class PO_From_Requisition_Test extends BaseTest{

	@Test
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.PO_From_Requisition();
		
	    PO_From_Requisition_Page pofr=new PO_From_Requisition_Page(driver);
	    pofr.fillUpTheForm();

	
	}	
	
	
}
	