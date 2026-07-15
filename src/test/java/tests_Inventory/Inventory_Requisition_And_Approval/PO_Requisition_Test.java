package tests_Inventory.Inventory_Requisition_And_Approval;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Quotation.A_Menubar_Quotation;
import pages_Inventory.inventory_Quotation.Request_For_Quotation_Page;
import pages_Inventory.inventory_Requisition_And_Approval.A_Menubar_RequistionAndApproval;
import pages_Inventory.inventory_Requisition_And_Approval.PO_Requisition_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class PO_Requisition_Test extends BaseTest{
			
 @Test
 public void executeTheTest() throws InterruptedException {
	 P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_Menubar_RequistionAndApproval port=new A_Menubar_RequistionAndApproval(driver);
		port.PO_Requisition();
		Thread.sleep(1000);
		PO_Requisition_Page porp=new PO_Requisition_Page(driver);
		porp.fillUpTheForm();
		
			
		
		Request_For_Quotation_Page rfq=new Request_For_Quotation_Page(driver);
		rfq.fillTheFormDirect();
 }
 	
}
		