package tests_Inventory.Inventory_Patient_issueN_Return;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Patient_IssueN_Return.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.inventory_Patient_IssueN_Return.OP_Return_Direct_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class OP_Return_Direct_Test extends BaseTest{

	@Test
	public void executeTest() throws InterruptedException {
		 P1_MiracleHIS login=new P1_MiracleHIS(driver);
			login.login_Inventory(jsonData.get("userName").asText(),jsonData.get("password").asText());
			Thread.sleep(1000);
			login.selectPreferedStore("OP Pharmacy");
			Thread.sleep(1000);
		    
			A_Menubar_Patient_IssueN_Return menu= new A_Menubar_Patient_IssueN_Return(driver);
			menu.OP_Return_Direct();
	       OP_Return_Direct_Page oprd=new OP_Return_Direct_Page(driver);
	       oprd.fillTheForm();
	}
}
	