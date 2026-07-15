package tests_Inventory.Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory.P1_LoginPage;
import pages_Inventory.inventory.P2_DashboardPage;
import pages_Inventory.inventory.P3_ChangeStorePage;
import pages_Inventory.inventory.PA_TC10_QutationRequestPage;

public class TC_INV_010_QuotationRequestEntry extends BaseTest{

	@Test	
	public void tc_10_quotationRequest() throws InterruptedException {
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
		PA_TC10_QutationRequestPage qrp=new PA_TC10_QutationRequestPage(driver);
		qrp.selectQuotation();
		
	}
	
}
