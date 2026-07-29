package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;

public class TC_INV_007_SupplierReturnRegister extends BaseTest{

	
	
	@Test
	public void toViewSupplierReturnRegister() throws InterruptedException {
		P1_LoginPage loginPage=new P1_LoginPage(driver);
		loginPage.login(jsonData.get("userName").asText(),jsonData.get("password").asText());	
		System.out.println("Login completed");
		
		Thread.sleep(1000);		
		System.out.println("Page2");		
		P2_DashboardPage dp=new P2_DashboardPage(driver);
		dp.selectInventoryReports();		
		Thread.sleep(1000);		
	}
}
