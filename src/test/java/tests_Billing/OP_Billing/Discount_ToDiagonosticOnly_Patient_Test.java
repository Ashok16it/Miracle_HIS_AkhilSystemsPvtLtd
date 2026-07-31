package tests_Billing.OP_Billing;

import org.testng.annotations.Test;

import Base.Miracle_HIS.BaseTest;
import pages_Billing.A_Billing_Login;
import pages_Billing.OP_Billing_Page;
import pages_Billing.OP_BillingS_Page.For_InvestigationsOnly_Page;
import pages_Registration.A_Registration_Login;
import pages_Registration.Diagonostic_Only_Regist_Page;	
	
public class Discount_ToDiagonosticOnly_Patient_Test extends BaseTest {


	@Test
    public void discountToDiagonosticOnlyPatient() throws InterruptedException {
    	// Registration Of Diagonostic Only Patient....................
    	A_Registration_Login arl=new A_Registration_Login(driver);
		arl.login_Registration(jsonData.get("userName").asText(),jsonData.get("password").asText());
		
        Diagonostic_Only_Regist_Page dorp=new Diagonostic_Only_Regist_Page(driver);
        dorp.diagonostic_only_Registration();
    	// Go To OP Billing............................................
    	A_Billing_Login blp=new A_Billing_Login(driver);
    	blp.menu_Billing();
    	//.................. OP Billing Page: For Investigation Service Only: Execution................
    	For_InvestigationsOnly_Page fipo=new For_InvestigationsOnly_Page(driver);
    	fipo.addInvestigations();
    	
    }
				
}
