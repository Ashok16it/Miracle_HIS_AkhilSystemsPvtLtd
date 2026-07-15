package tests_Inventory.Inventory_Requisition_And_Approval;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Quotation.Request_For_Quotation_Page;
import pages_Inventory.inventory_Requisition_And_Approval.A_Menubar_RequistionAndApproval;
import pages_Inventory.inventory_Requisition_And_Approval.Department_Requisition_Page;
import pages_Inventory.inventory_Requisition_And_Approval.PO_Requisition_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;
@Listeners(Utilities.ListenerClass.class)
public class Zcontinuation_ReqNApproval extends BaseTest{

	@Test(priority=1)
	public void PO_Requisition_And_Approval() throws InterruptedException {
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
	@Test(priority=2)
	public void Department_Requisition_Test() throws InterruptedException {
	 P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_Menubar_RequistionAndApproval port=new A_Menubar_RequistionAndApproval(driver);
		port.Dept_Requisition();
		Thread.sleep(1000);
		Department_Requisition_Page drp=new Department_Requisition_Page(driver);
		drp.fillUpTheForm();

	}
	
	
}
