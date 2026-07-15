package tests_Inventory.Inventory_Patient_issueN_Return;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Patient_IssueN_Return.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Issue_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Issue_RequestFromWard_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Issue_To_CreatePrescription_For_Ward_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Return_By_PatientSearch_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.OP_Return_Direct_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.OP_Return_Registered_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.OP_Sale_Direct_Page;
import pages_Inventory.inventory_Patient_IssueN_Return.OP_Sale_Registered_Patient_Page;
import pages_Inventory.inventory____Login.P2_DashboardPage;
@Listeners(Utilities.ListenerClass.class)
public class ZcontinuationPatientIssueNReturn extends BaseTest{
	

	@Test(priority=1)
	public void OP_Sale_Registered_Patient() throws InterruptedException {
		System.out.println("Paitient Issues And Return Gest Cases Started Now");
	// .....................This is only to change store specially to OP Pharmacy..............
		P2_DashboardPage dbp=new P2_DashboardPage(driver);
		dbp.Change_Store();
		Thread.sleep(1000);
		dbp.PreferedStore("OP Pharmacy");
		Thread.sleep(1000);
	//...............................................................................................    
		A_Menubar_Patient_IssueN_Return menu=new A_Menubar_Patient_IssueN_Return(driver);
		menu.OP_sale();
		
		OP_Sale_Registered_Patient_Page opSale=new OP_Sale_Registered_Patient_Page(driver);
		opSale.registered_Patient();	
	//...............................................................
		Thread.sleep(3000);
		WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
		closeReceipt.click();
		Thread.sleep(2000);
	
	}
	@Test(priority=2)
	public void OP_Sale_Direct() throws InterruptedException {

		A_Menubar_Patient_IssueN_Return menu=new A_Menubar_Patient_IssueN_Return(driver);
		menu.OP_sale();
		
		OP_Sale_Direct_Page opsd=new OP_Sale_Direct_Page(driver);
		opsd.fillTheForm();
		Thread.sleep(2000);
	//............................................................................
		WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
		closeReceipt.click();
		Thread.sleep(2000);
}	
	 @Test(priority=3)
	  public void OP_Return_Registered() throws InterruptedException {
			A_Menubar_Patient_IssueN_Return menu= new A_Menubar_Patient_IssueN_Return(driver);
			menu.OP_Return();
			
			OP_Return_Registered_Page oprt=new OP_Return_Registered_Page(driver);
			oprt.opdDrugReturn();
			Thread.sleep(2000);
	//........................................................
			WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
			closeReceipt.click();
			Thread.sleep(2000);
	  }
	@Test(priority=4)
	public void OP_Return_Direct() throws InterruptedException {
		    
			A_Menubar_Patient_IssueN_Return menu= new A_Menubar_Patient_IssueN_Return(driver);
			menu.OP_Return_Direct();
			Thread.sleep(1000);
			OP_Return_Direct_Page oprd=new OP_Return_Direct_Page(driver);
		    oprd.fillTheForm();
		    Thread.sleep(2000);
  //........................................................
		WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
		closeReceipt.click();
		Thread.sleep(2000);	    
	
	}
	
	 @Test(priority=5)
		public void IPD_Issue_requestFromWard() throws InterruptedException {
		 P2_DashboardPage pdb=new P2_DashboardPage(driver);
		 pdb.Change_Store();
		 Thread.sleep(1000);
		 pdb.PreferedStore("Medical Store");
		 Thread.sleep(1000);
//..............................................................................	   
			A_Menubar_Patient_IssueN_Return pinr=new  A_Menubar_Patient_IssueN_Return(driver);
			pinr.IPD_Issue();
			
			IPD_Issue_RequestFromWard_Page rfw=new IPD_Issue_RequestFromWard_Page(driver);
			rfw.fillForm();
			//........................................................
			WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
			closeReceipt.click();
			Thread.sleep(2000);
			
		}
	 @Test(priority=6)
		public void IPD_Issue() throws InterruptedException {
			A_Menubar_Patient_IssueN_Return menu=new A_Menubar_Patient_IssueN_Return(driver);
			menu.IPD_Issue();
			
			IPD_Issue_Page ipdp=new IPD_Issue_Page(driver);
			ipdp.fillForm();
			//........................................................
			WebElement closeReceipt= driver.findElement(By.xpath("//a[contains(@title,'Close')]"));
			closeReceipt.click();
			Thread.sleep(2000);
				
		}	
	 @Test(priority=7)
		public void IPD_Issue_To_CreatePrescription_For_Ward() throws InterruptedException {
		
			P2_DashboardPage db=new P2_DashboardPage(driver);
			db.MenuBtn();
			Thread.sleep(1000);
			db.MenuBtn();
			db.WardManagement();
		//>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>
			IPD_Issue_To_CreatePrescription_For_Ward_Page ipdw=new IPD_Issue_To_CreatePrescription_For_Ward_Page(driver);
			ipdw.get_Prescription_For_IP();	
			Thread.sleep(2000);
		} 
	 @Test(priority=8)
		public void IPD_Return_ByPatientSearch() throws InterruptedException {
		A_Menubar_Patient_IssueN_Return pinr=new  A_Menubar_Patient_IssueN_Return(driver);
		pinr.IPD_Return();
		Thread.sleep(2000);
		
		IPD_Return_By_PatientSearch_Page ipdr=new IPD_Return_By_PatientSearch_Page(driver);
		ipdr.throughPatientSearch();
		
	// To change Back to the Medical Store From the OP Pharmacy...............
		P2_DashboardPage dbp=new P2_DashboardPage(driver);
		dbp.Change_Store();
		Thread.sleep(1000);
		dbp.PreferedStore("Medical Store");
		Thread.sleep(1000);
	 
	 }
	
	
	
}
