package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.P5_PurchaseOrderPage;
import pages_Inventory.Z_inventory.POItemDetails;
import pages_Inventory.Z_inventory.PONextPurchasePage;

public class TC_INV_001_CreatePOFunctionality extends BaseTest {

		
	@Test
	public void puchaseOrderCreation() throws InterruptedException {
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
		poitm.addAndSaveRepeat();	
		
		Thread.sleep(2000);
		PONextPurchasePage poNext=new PONextPurchasePage(driver);
		poNext.purchaseOrderCreation();
		Thread.sleep(3000);
	}
}
