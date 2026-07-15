package tests_Inventory.Inventory_Consignment_Details;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Consignment_Details.A_Menubar_Consignment_Deatils;
import pages_Inventory.inventory_Consignment_Details.Raise_PO_GRN_IPissue_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class Raise_PO_GRN_IPIssue_Test extends BaseTest{

	@Test
	public void raise_PO() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		A_Menubar_Consignment_Deatils mcd=new A_Menubar_Consignment_Deatils(driver);
		mcd.raise_PO_GRN_IPissue();
	
		Raise_PO_GRN_IPissue_Page rpo= new Raise_PO_GRN_IPissue_Page(driver);
		rpo.fillupTheForm();
		
	}
}
