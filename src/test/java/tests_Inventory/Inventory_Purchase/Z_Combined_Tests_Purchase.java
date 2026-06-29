package tests_Inventory.Inventory_Purchase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Inventory.BaseTest;
import pages_Inventory.inventory_Patient_IssueN_Return.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.inventory_Patient_IssueN_Return.OP_Sale_Registered_Patient_Page;
import pages_Inventory.inventory_Purchsae.A_MenuBar_Purchase;
import pages_Inventory.inventory_Purchsae.GRN_Against_PO_Page;
import pages_Inventory.inventory_Purchsae.GRN_Direct_Page;
import pages_Inventory.inventory_Purchsae.PO_From_Requisition_Page;
import pages_Inventory.inventory_Purchsae.Purchase_Order_Page;
import pages_Inventory.inventory_Purchsae.Supplier_Return_Page;
import pages_Inventory.inventory_Purchsae.Work_Order_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;
import pages_Inventory.inventory____Login.P2_DashboardPage;
@Listeners(Utilities.ListenerClass.class)
public class Z_Combined_Tests_Purchase extends BaseTest {

	@Test(priority=1)
	public void Purchase_Order() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.purchase_Order();
		
	    Purchase_Order_Page pop=new Purchase_Order_Page(driver);
	    pop.fillTheForm();
	}	
	
	@Test(priority=2)
	public void GRN_Against_PO() throws InterruptedException {
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.GRN_GoodReceiptNotes();
				
	   GRN_Against_PO_Page gapp=new GRN_Against_PO_Page(driver);
	   gapp.fillTheForm_GRNAgainstPO();				
	}
	@Test(priority=3)
	public void executeTest_GRN_Direct() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.GRN_GoodReceiptNotes();
		
		GRN_Direct_Page cgrn=new GRN_Direct_Page(driver);
		cgrn.fillTheForm();		
	}	
		
	@Test(priority=4)
	public void Work_Order_Test() throws InterruptedException {
		
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.WorkOrder();
		
	    Work_Order_Page wop=new Work_Order_Page(driver);
	    wop.createWorkOrderForm();
	    
	    By closePrint=By.xpath("//a[contains(@title,'Close')]");
	    driver.findElement(closePrint).click();
	    Thread.sleep(1000);
	    
	}	

	@Test(priority=5)
	public void PO_From_Requisition() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.PO_From_Requisition();
		
	    PO_From_Requisition_Page pofr=new PO_From_Requisition_Page(driver);
	    pofr.fillUpTheForm();

	
	}	
	
	@Test(priority=6)
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.SupplierReturn();
		
	   Supplier_Return_Page srp=new Supplier_Return_Page(driver);
	   srp.supplierReturnForm();
	}	
	
}
