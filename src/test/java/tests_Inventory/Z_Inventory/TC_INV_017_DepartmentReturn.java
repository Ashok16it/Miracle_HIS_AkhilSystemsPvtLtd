package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.PA11_DepartmentReturnPage;
import pages_Inventory.Z_inventory.PA11_IssuesAndReceipt;

public class TC_INV_017_DepartmentReturn extends BaseTest{

	
	
	@Test
	public void validateReturnOfUnusedStock() throws InterruptedException {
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
			
		System.out.println("Page11=: Issues&receipt Page");
		PA11_IssuesAndReceipt iAndR=new PA11_IssuesAndReceipt(driver);
		iAndR.selectDepartmentReturn();
		Thread.sleep(1000);
		
		System.out.println("Page: Department Return Page");
		PA11_DepartmentReturnPage dRp=new PA11_DepartmentReturnPage(driver);
		dRp.fillDeparmentReturnForm();
		
		
	}
}
