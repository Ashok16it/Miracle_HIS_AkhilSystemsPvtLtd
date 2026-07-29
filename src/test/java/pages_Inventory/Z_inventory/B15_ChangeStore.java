package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class B15_ChangeStore {

	WebDriver driver;
	public B15_ChangeStore(WebDriver driver) {
		this.driver=driver;
	}
	   By changeStore=By.xpath("(//span[contains(text(),'Change Store')])[1]");
	public void selectChange_Store() throws InterruptedException {
		Thread.sleep(2000);
		By rightArrow=By.xpath("(//a[contains(text(),'&nbsp;')])[2]");
		driver.findElement(rightArrow).click();
		Thread.sleep(500);
		driver.findElement(rightArrow).click();
		Thread.sleep(500);
		driver.findElement(rightArrow).click();
		Thread.sleep(1000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(changeStore)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(changeStore).click();
	}	
}
