package tests_Inventory.Z_Inventory;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.P5_PurchaseOrderPage;
import pages_Inventory.Z_inventory.P9_WorkOrderPage;

public class TC_INV_005_WorkOrderCreation extends BaseTest{
	
	@Test
	public void functionalityOfWorkOrderCreation() throws InterruptedException {
		P1_LoginPage loginPage5=new P1_LoginPage(driver);
		loginPage5.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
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
		tp.selectWorkOrder();
		Thread.sleep(2000);
		
		System.out.println("Work Order Page");
		P9_WorkOrderPage wop=new P9_WorkOrderPage(driver);
		wop.fillWorkOrderForm();
		
		
			
			
	}
	
	
}
