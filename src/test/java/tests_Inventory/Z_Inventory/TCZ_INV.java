package tests_Inventory.Z_Inventory;

import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.A_login_Inventory;
import pages_Inventory.Z_inventory.B15_ChangeStore;
import pages_Inventory.Z_inventory.B6_Patient_issueAndreturn;
import pages_Inventory.Z_inventory.P1_LoginPage;
import pages_Inventory.Z_inventory.P2_DashboardPage;
import pages_Inventory.Z_inventory.P3_ChangeStorePage;
import pages_Inventory.Z_inventory.P4_TransactionPage;
import pages_Inventory.Z_inventory.P5_PurchaseOrderPage;
import pages_Inventory.Z_inventory.P8_GRN_Page;
import pages_Inventory.Z_inventory.P9_WorkOrderPage;
import pages_Inventory.Z_inventory.PA10_SupplierReturnPage;
import pages_Inventory.Z_inventory.PA12_OpeningBalance;
import pages_Inventory.Z_inventory.PA22_UtilityBlock;
import pages_Inventory.Z_inventory.PA23_1_ItemBatchAudit;
import pages_Inventory.Z_inventory.PA23_ModifyBatchDetails;
import pages_Inventory.Z_inventory.PA_TC10_QutationRequestPage;
import pages_Inventory.Z_inventory.POItemDetails;
import pages_Inventory.Z_inventory.PONextPurchasePage;
import pages_Inventory.Z_inventory.P_B6_OP_Return;
import pages_Inventory.Z_inventory.P_B6_OP_Sale;

@Listeners(Utilities.ListenerClass.class)
public class TCZ_INV extends BaseTest{

@Test(priority=1)
public void tc_001_createPOFunctionality() throws InterruptedException {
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
	poitm.addAndSave();	
	
	Thread.sleep(2000);
	PONextPurchasePage poNext=new PONextPurchasePage(driver);
	poNext.purchaseOrderCreation();
	Thread.sleep(2000);
	System.out.println();

}

@Test(priority = 2)
public void tc_002_purchaseOrderAuthorization() throws InterruptedException {
	
	Thread.sleep(2000);
	PONextPurchasePage poNext = new PONextPurchasePage(driver);
	poNext.poAuthorisationWhenAlreadyCreated();
	Thread.sleep(3000);
	System.out.println();
}
@Test(priority=3)
public void tc_005_functionalityOfWorkOrderCreation() throws InterruptedException {
	
	System.out.println("Page4: Transaction Page");
	P4_TransactionPage tp= new P4_TransactionPage(driver);
	tp.selectWorkOrder();
	Thread.sleep(2000);
	
	System.out.println("Work Order Page");
	P9_WorkOrderPage wop=new P9_WorkOrderPage(driver);
	wop.fillWorkOrderForm();	
		
}
	@Test(priority=4)
	public void tc_006_checkFunctionalityOfSupplierReturn() throws InterruptedException {
			
		System.out.println("Page4: Transaction Page");
		P4_TransactionPage tp= new P4_TransactionPage(driver);
		tp.selectSupplierReturn();
		Thread.sleep(2000);
		
		System.out.println("Supplier Return Page ");
		PA10_SupplierReturnPage srp=new PA10_SupplierReturnPage(driver);
		srp.fillSupplierReturnForm();
	}
@Test(priority=5)
public void tc_009_toValidateEntryOfOpeningBalanceOfAnItem() throws InterruptedException {
	
	Thread.sleep(2000);
	System.out.println("Page2");
	P2_DashboardPage dp = new P2_DashboardPage(driver);
	dp.selectMenuBtn();
	Thread.sleep(1000);
	
	PA12_OpeningBalance obp=new PA12_OpeningBalance(driver);
	obp.openingBalanceAfterSelectStore();
}	
@Test(priority=6)
public void tc_10_quotationRequest() throws InterruptedException{
	Thread.sleep(1000);	
	PA_TC10_QutationRequestPage qrp=new PA_TC10_QutationRequestPage(driver);
	qrp.selectQuotation();
	
}

@Test(priority=7)
public void tc_029_toVerifyModificationOfBatchDetails() throws InterruptedException {
		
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

@Test(priority=8)
public void tc_004_creatingGRNAgainstPO() throws InterruptedException {
	P8_GRN_Page grnPage=new P8_GRN_Page(driver);
	grnPage.grnAgainstExistingPO();
}

@Test(priority=11)
public void TC_020_OPDrugSale() throws InterruptedException {
	//A_login_Inventory alogin=new A_login_Inventory(driver);
	//alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
	//alogin.selectInventory();
	//alogin.selectStore();
	Thread.sleep(2000);
	B15_ChangeStore cs=new B15_ChangeStore(driver);
	cs.selectChange_Store();
	
	A_login_Inventory login=new A_login_Inventory(driver);
	login.selectPreferedStore("OP Pharmacy");
	
	B6_Patient_issueAndreturn pir=new B6_Patient_issueAndreturn(driver);
	pir.OP_sale();
	
	P_B6_OP_Sale ops=new P_B6_OP_Sale(driver);
	ops.saleDrugForRegisteredOP_Patient();	
	
	By closeBtn=By.xpath("//a[contains(@title,'Close')]");
	driver.findElement(closeBtn).click();
	Thread.sleep(2000);
	
	By arrowUp=By.xpath("//div[@id='RAD_SPLITTER_PANE_CONTENT_ctl00_RadPane2']");
	driver.findElement(arrowUp).click();
	Thread.sleep(500);
	driver.findElement(arrowUp).click();
}
@Test(priority=12)

public void TC_021_OPDrugReturn() throws InterruptedException {
	//A_login_Inventory alogin=new A_login_Inventory(driver);
	//alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
	//alogin.selectInventory();
	//alogin.selectStore();
	
	Thread.sleep(2000);
	B15_ChangeStore cs=new B15_ChangeStore(driver);
	cs.selectChange_Store();
	
	A_login_Inventory login=new A_login_Inventory(driver);
	login.selectPreferedStore("OP Pharmacy");
	
	B6_Patient_issueAndreturn pir=new B6_Patient_issueAndreturn(driver);
	pir.OP_Return();
	
	P_B6_OP_Return opr=new P_B6_OP_Return(driver);
	opr.opdDrugReturn();	
	Thread.sleep(3000);	
	
}
@Test(priority=13)
public void TC_20_OPSale_WithoutPrescription() {
	
}
}
