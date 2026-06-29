package pages_Inventory.inventory_Consignment_Details;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class A_Menubar_Consignment_Deatils {

	WebDriver driver;
	public A_Menubar_Consignment_Deatils(WebDriver driver) {
		this.driver=driver;
	}
	By consingnmentDetails=By.xpath("//span[contains(normalize-space(),'Consignment Details')]");
	public void raise_PO_GRN_IPissue() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(consingnmentDetails)).perform();	
		Thread.sleep(1000);
		
		By raisePO_GRN=By.xpath("//span[contains(normalize-space(),'Raise PO/GRN')]");
		driver.findElement(raisePO_GRN).click();
		Thread.sleep(1000);
	}
	
}
