package tests_Inventory.Z_Inventory;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.PA22_UtilityBlock;
import pages_Inventory.Z_inventory.PA23_1_ItemBatchAudit;
import pages_Inventory.Z_inventory.PA23_ModifyBatchDetails;

public class TC_INV_029_ModifyBatchDetails extends BaseTest{

	@Test
	public void toVerifyModificationOfBatchDetails() throws InterruptedException {
		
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
		PA22_UtilityBlock ub=new PA22_UtilityBlock(driver);
        ub.selectModifyBatchDetails();
		Thread.sleep(1000);
		
		System.out.println("Page: Modify Batch Details");
		PA23_ModifyBatchDetails mbd=new PA23_ModifyBatchDetails(driver);
		mbd.filltheForm();
			
		PA23_1_ItemBatchAudit iba=new PA23_1_ItemBatchAudit(driver);
		iba.fillItemBatchform();
		
	}
	
	
}
