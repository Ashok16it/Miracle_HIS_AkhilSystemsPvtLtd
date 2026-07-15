	package tests_Inventory.Inventory_Patient_issueN_Return;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Patient_IssueN_Return.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.inventory_Patient_IssueN_Return.IPD_Issue_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class IPD_Issue_Test extends BaseTest{

	@Test
	public void fillForm() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory(jsonData.get("userName").asText(),jsonData.get("password").asText());
		Thread.sleep(1000);
		login.selectPreferedStore("OP Pharmacy");
		Thread.sleep(1000);
	    
		A_Menubar_Patient_IssueN_Return menu=new A_Menubar_Patient_IssueN_Return(driver);
		menu.IPD_Issue();
		
		IPD_Issue_Page ipdp=new IPD_Issue_Page(driver);
		ipdp.fillForm();
			
	}	
}
	