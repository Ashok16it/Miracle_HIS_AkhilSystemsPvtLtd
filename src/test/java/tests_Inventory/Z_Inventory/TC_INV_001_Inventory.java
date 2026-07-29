package tests_Inventory.Z_Inventory;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.P5_PurchaseOrderPage;
import pages_Inventory.Z_inventory.P8_GRN_Page;
import pages_Inventory.Z_inventory.POItemDetails;
import pages_Inventory.Z_inventory.PONextPurchasePage;

@Listeners(Utilities.ListenerClass.class)
public class TC_INV_001_Inventory extends BaseTest {
	
@Test(priority=1)			
public void TC_INV_001_Functionality_To_Create_PO() throws InterruptedException {
		
	P1_LoginPage loginPage=new P1_LoginPage(driver);
	loginPage.login(jsonData.get("userName").asText(),jsonData.get("password").asText());	
	System.out.println("Login completed");
	
	Thread.sleep(1000);		
	System.out.println("Page2");			
	P2_DashboardPage dp=new P2_DashboardPage(driver);
	dp.selectInventory();		
	Thread.sleep(1000);			
		
	System.out.println("Page 3: Change Store Page");	
	P3_ChangeStorePage csp=new P3_ChangeStorePage(driver);				
	csp.selectStore();
	Thread.sleep(1000);			
		
	System.out.println("Page4: Transaction Page");
	P4_TransactionPage tp= new P4_TransactionPage(driver);
	tp.selectPurchase();
		
	System.out.println("Page5: On Purchase Order Page");	
	Thread.sleep(1000);	
	P5_PurchaseOrderPage pop=new P5_PurchaseOrderPage(driver);;		
	pop.fillForm();
			
	POItemDetails poitm=new POItemDetails(driver);
	//poitm.onlySave();	
	
	Thread.sleep(5000);			
	//pop.fillFormSecondtimes();					
		
	Thread.sleep(2000);	
	poitm.addAndSave();	
	
	Thread.sleep(2000);
	PONextPurchasePage poNext=new PONextPurchasePage(driver);
	poNext.verificationPage();
	Thread.sleep(3000);
		
	//::::::::::::::::::: Next WorkFlow::::::::::::::::::::::::::::
	System.out.println("Now P6_GRN_Page si running.");
	P8_GRN_Page grnPage=new P8_GRN_Page(driver);
	grnPage.grnAgainstExistingPO();
}			
	

	

}