package tests_Inventory.Quotation_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Purchsae_Page.A_MenuBar_Purchase;
import pages_Inventory.Quotation_Page.A_Menubar_Quotation;
import pages_Inventory.Quotation_Page.Request_For_Quotation_Page;	

public class Request_For_Quotation_Test extends BaseTest{	

	@Test
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_Menubar_Quotation mq=new A_Menubar_Quotation(driver);
		mq.request_for_quotation();
		
		Request_For_Quotation_Page rfq=new Request_For_Quotation_Page(driver);
		rfq.fillTheFormDirect();
	}				
	
}
				