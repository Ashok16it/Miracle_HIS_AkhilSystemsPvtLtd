package tests_Inventory.Inventory_Quotation;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Purchsae.A_MenuBar_Purchase;
import pages_Inventory.inventory_Quotation.A_Menubar_Quotation;
import pages_Inventory.inventory_Quotation.Request_For_Quotation_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;	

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
			