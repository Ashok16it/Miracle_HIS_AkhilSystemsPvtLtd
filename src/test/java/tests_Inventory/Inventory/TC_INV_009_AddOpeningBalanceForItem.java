package tests_Inventory.Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory.P1_LoginPage;
import pages_Inventory.inventory.P2_DashboardPage;
import pages_Inventory.inventory.P3_ChangeStorePage;
import pages_Inventory.inventory.PA12_OpeningBalance;

public class TC_INV_009_AddOpeningBalanceForItem extends BaseTest {

	@Test	
	public void toValidateEntryOfOpeningBalanceOfAnItem() throws InterruptedException {
		P1_LoginPage loginPage = new P1_LoginPage(driver);
		loginPage.login(jsonData.get("userName").asText(), jsonData.get("password").asText());
		System.out.println("Login completed");

		Thread.sleep(1000);
		System.out.println("Page2");
		P2_DashboardPage dp = new P2_DashboardPage(driver);
		dp.selectInventory();
		Thread.sleep(1000);
		
		PA12_OpeningBalance obp=new PA12_OpeningBalance(driver);
		obp.openingBalanceForm();

	}	
	
}
