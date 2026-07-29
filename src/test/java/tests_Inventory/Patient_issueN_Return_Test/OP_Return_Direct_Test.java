package tests_Inventory.Patient_issueN_Return_Test;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Patient_IssueN_Return_Page.A_Menubar_Patient_IssueN_Return;
import pages_Inventory.Patient_IssueN_Return_Page.OP_Return_Direct_Page;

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
	