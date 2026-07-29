package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.PA10_SupplierReturnPage;

public class TC_INV_006_SupplierReturnFunctionality extends BaseTest {
@Test	
public void checkFunctionalityOfSupplierReturn() throws InterruptedException {
	P1_LoginPage loginPage6=new P1_LoginPage(driver);
	loginPage6.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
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
	tp.selectSupplierReturn();
	Thread.sleep(2000);
	
	System.out.println("Supplier Return Page ");
	PA10_SupplierReturnPage srp=new PA10_SupplierReturnPage(driver);
	srp.fillSupplierReturnForm();
}
	
}
