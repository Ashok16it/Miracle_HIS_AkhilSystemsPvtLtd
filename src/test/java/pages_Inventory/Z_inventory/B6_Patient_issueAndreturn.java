package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class B6_Patient_issueAndreturn {

	WebDriver driver;
	public B6_Patient_issueAndreturn(WebDriver driver) {
		this.driver=driver;
	}	
	
	  By patientInRlink =By.xpath("//span[contains(text(),'Patient Issue/Return')]");
		
		public void OP_sale() throws InterruptedException {
			Thread.sleep(3000);
			Actions action=new Actions(driver);
			action.moveToElement(driver.findElement(patientInRlink)).perform();	
			Thread.sleep(1000);
			WebElement opSale=driver.findElement(By.xpath("//span[contains(text(),'OP Sale')]"));
			opSale.click();		
	}
		public void OP_Return() throws InterruptedException {
			Thread.sleep(3000);
			Actions action=new Actions(driver);
			action.moveToElement(driver.findElement(patientInRlink)).perform();	
			Thread.sleep(1000);
			By opReturn=By.xpath("(//span[contains(text(),'OP Return')])[1]");
			driver.findElement(opReturn).click();
			Thread.sleep(1000);
		}
}

