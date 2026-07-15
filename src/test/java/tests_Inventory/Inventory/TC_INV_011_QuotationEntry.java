package tests_Inventory.Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory.P1_LoginPage;
import pages_Inventory.inventory.P2_DashboardPage;
import pages_Inventory.inventory.P3_ChangeStorePage;
import pages_Inventory.inventory.P4_TransactionPage;
import pages_Inventory.inventory.PA_TC11_QuotationEntry;

public class TC_INV_011_QuotationEntry extends BaseTest {

	
	@Test
	public void quotationEntryForm() throws InterruptedException {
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
		Thread.sleep(2000);				
			
		System.out.println("Page4: Transaction Page");
		P4_TransactionPage tp= new P4_TransactionPage(driver);
		tp.selectQuotationEntry();
		
		PA_TC11_QuotationEntry qefp=new PA_TC11_QuotationEntry(driver);
		qefp.quotationEntryForm();
	}
	
}
