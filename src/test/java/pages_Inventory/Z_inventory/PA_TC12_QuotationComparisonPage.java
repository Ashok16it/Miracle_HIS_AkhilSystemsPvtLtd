package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PA_TC12_QuotationComparisonPage {
    WebDriver driver;
    
    public void quotationComarisonForm() throws InterruptedException {
    	By RFQ=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_RdlList_1']");
    	driver.findElement(RFQ).click();
    	Thread.sleep(2000);
    }
    
}
