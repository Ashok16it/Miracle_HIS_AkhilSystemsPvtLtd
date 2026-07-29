package tests_Inventory.Consignment_Details_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Consignment_Details_Page.A_Menubar_Consignment_Deatils;
import pages_Inventory.Consignment_Details_Page.Raise_PO_GRN_IPissue_Page;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;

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
