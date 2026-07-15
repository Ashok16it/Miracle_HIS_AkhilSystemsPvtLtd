package tests_Inventory.Inventory_Utilities;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.inventory_Utility.A_MenuBar_Utility_Page;
import pages_Inventory.inventory_Utility.ItemWise_Stock_Page;
import pages_Inventory.inventory_Utility.Modify_Batch_Details_Page;
import pages_Inventory.inventory____Login.P1_MiracleHIS;

public class ItemWise_Stock_Test extends BaseTest {	
	
	@Test
	public void executeTest() throws InterruptedException {
	P1_MiracleHIS login=new P1_MiracleHIS(driver);
	login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
	
	A_MenuBar_Utility_Page amup=new A_MenuBar_Utility_Page(driver);
    amup.ItemWise_Stock();
	
    ItemWise_Stock_Page iwsp=new ItemWise_Stock_Page(driver);
	iwsp.fillUpTheForm();
}}
