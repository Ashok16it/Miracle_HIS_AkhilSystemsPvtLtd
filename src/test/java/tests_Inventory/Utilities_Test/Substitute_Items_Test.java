package tests_Inventory.Utilities_Test;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Inventory.Login__Inventory.P1_MiracleHIS;
import pages_Inventory.Utility_Page.A_MenuBar_Utility_Page;
import pages_Inventory.Utility_Page.ItemWise_Stock_Page;
import pages_Inventory.Utility_Page.Substitute_Items_Page;

public class Substitute_Items_Test extends BaseTest {

	@Test
	public void executeTest() throws InterruptedException {
	P1_MiracleHIS login=new P1_MiracleHIS(driver);
	login.login_Inventory_changeStore(jsonData.get("userName").asText(),jsonData.get("password").asText());
	
	A_MenuBar_Utility_Page amup=new A_MenuBar_Utility_Page(driver);
    amup.Substitute_Items();
	
    Substitute_Items_Page sip=new Substitute_Items_Page(driver);
    sip.fillUpTheForm();
    
	
}}
