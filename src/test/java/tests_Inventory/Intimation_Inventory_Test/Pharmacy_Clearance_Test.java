package tests_Inventory.Intimation_Inventory_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Intimation_Inventory_Page.Update_Status_Page;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;

public class Pharmacy_Clearance_Test extends BaseTest {

 @Test
 public void pharmacy_ClearanceExecute() throws InterruptedException {
	 P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
		Update_Status_Page usp=new Update_Status_Page(driver);
		usp.pharmacy_Clearance();
 }

}
 	