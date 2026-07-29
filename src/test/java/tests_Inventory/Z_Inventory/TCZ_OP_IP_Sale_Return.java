package tests_Inventory.Z_Inventory;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Z_inventory.A_login_Inventory;
import pages_Inventory.Z_inventory.B6_Patient_issueAndreturn;
import pages_Inventory.Z_inventory.P_B6_OP_Return;
import pages_Inventory.Z_inventory.P_OPSale_forAll;

public class TCZ_OP_IP_Sale_Return extends BaseTest {

	@Test(priority=1)
	public void saleDrugForOP_Patient_WithoutPrescription() throws InterruptedException {
		A_login_Inventory alogin=new A_login_Inventory(driver);
		alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
		System.out.println("Login completed");
		alogin.selectInventory();
		alogin.selectPreferedStore("OP Pharmacy");
		
		B6_Patient_issueAndreturn pinr=new B6_Patient_issueAndreturn(driver);
		pinr.OP_sale();
		Thread.sleep(1000);
		
		P_OPSale_forAll opsa=new P_OPSale_forAll(driver);
		opsa.OPDSale_WithoutPrescription();
		Thread.sleep(5000);
		
//.............................................................
		By closeBtn=By.xpath("//a[contains(@title,'Close')]");
		driver.findElement(closeBtn).click();
		Thread.sleep(2000);
		
		By arrowUp=By.xpath("//div[@id='RAD_SPLITTER_PANE_CONTENT_ctl00_RadPane2']");
		driver.findElement(arrowUp).click();
		Thread.sleep(500);
		driver.findElement(arrowUp).click();
	}
	@Test(priority=2)
	public void opdSaleWithPrescrioption() throws InterruptedException {
		
			A_login_Inventory alogin=new A_login_Inventory(driver);
			//alogin.login(jsonData.get("userName").asText(),jsonData.get("password").asText());
			//System.out.println("Login completed");
			alogin.selectMenuBtn();
			alogin.selectEMR();
			
			P_OPSale_forAll opsp=new P_OPSale_forAll(driver);
			opsp.OPDSaleWithPrescription();
			Thread.sleep(1000);	
			By closeBtn=By.xpath("//a[contains(@title,'Close')]");
			driver.findElement(closeBtn).click();
			Thread.sleep(2000);
			
			By arrowUp=By.xpath("//div[@id='RAD_SPLITTER_PANE_CONTENT_ctl00_RadPane2']");
			driver.findElement(arrowUp).click();
			Thread.sleep(500);
			driver.findElement(arrowUp).click();
		}	
	@Test(priority=3)
	public void returnDrugForOP_Patient() throws InterruptedException {
		/*
		 * A_login_Inventory alogin=new A_login_Inventory(driver);
		 * alogin.login(jsonData.get("userName").asText(),jsonData.get("password").
		 * asText()); System.out.println("Login completed"); alogin.selectInventory();
		 * alogin.selectPreferedStore("OP Pharmacy");
		 */
		
		B6_Patient_issueAndreturn pinr=new B6_Patient_issueAndreturn(driver);
		pinr.OP_Return();
		
		P_B6_OP_Return opr=new P_B6_OP_Return(driver);	
		opr.opdDrugReturn();
	}
	
	
	
	
	
	
}
