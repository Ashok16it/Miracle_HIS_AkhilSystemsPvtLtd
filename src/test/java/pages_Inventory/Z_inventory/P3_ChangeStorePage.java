package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

public class P3_ChangeStorePage {

	WebDriver driver;
	
	 public P3_ChangeStorePage(WebDriver driver) {
		 this.driver=driver;
		 
	 }	
	 
	 By selectStore=By.xpath("(//input[contains(@type,'text')])[3]");
	 By submitBtn=By.xpath("(//input[contains(@type,'submit')])[2]");
	 
	 
	// Methode to Select Type.
	 public void selectStore() throws InterruptedException {
		 
		 driver.findElement(selectStore).sendKeys("Medical Store");
		 
		 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
		 Thread.sleep(1000);
		 driver.findElement(submitBtn).click();
		 Thread.sleep(2000);
	 }
	 
	 
	 
}
