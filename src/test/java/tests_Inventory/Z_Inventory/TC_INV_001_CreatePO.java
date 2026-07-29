package tests_Inventory.Z_Inventory;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.P5_PoRandomPage;
import pages_Inventory.Z_inventory.P6_POItemDetails;
import pages_Inventory.Z_inventory.PONextPurchasePage;

@Listeners(Utilities.ListenerClass.class)
public class TC_INV_001_CreatePO extends BaseTest{
		
   @Test 
    public void functionalityOfPOCreation() throws InterruptedException {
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
	P5_PoRandomPage pop=new P5_PoRandomPage(driver);		
	pop.purchaseOrderForm();
			
	P6_POItemDetails p6po=new P6_POItemDetails(driver);	
	p6po.itemDetailedForm();
		
	PONextPurchasePage poNext=new PONextPurchasePage(driver);
	poNext.verificationPage();
	Thread.sleep(3000);
}
}