package tests_Inventory.Purchase_Test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Purchsae_Page.A_MenuBar_Purchase;
import pages_Inventory.Purchsae_Page.Purchase_Order_Page;
import pages_Inventory.Purchsae_Page.Work_Order_Page;

public class Work_Order_Test extends BaseTest {

	@Test
	public void executeTest() throws InterruptedException {
		P1_MiracleHIS login=new P1_MiracleHIS(driver);
		login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
			
		A_MenuBar_Purchase pr=new A_MenuBar_Purchase(driver);
		pr.WorkOrder();
		
	    Work_Order_Page wop=new Work_Order_Page(driver);
	    wop.createWorkOrderForm();
	    
	   // By closePrint=By.xpath("//a[contains(@title,'Close')]");
	   // driver.findElement(closePrint).click();
	   // Thread.sleep(1000);
	    
	}
	
	
	
}
