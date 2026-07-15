package tests_Inventory.Inventory_Purchase;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Purchsae.A_MenuBar_Purchase;
import pages_Inventory.inventory_Purchsae.Purchase_Order_Page;
import pages_Inventory.inventory_Purchsae.Work_Order_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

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
