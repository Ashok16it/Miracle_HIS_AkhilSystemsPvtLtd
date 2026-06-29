package pages_Inventory.inventory_Utility;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Substitute_Items_Page {
WebDriver driver;
public Substitute_Items_Page(WebDriver driver) {
	this.driver=driver;
}
	public void fillUpTheForm() throws InterruptedException {
		
		for(int i=1; i<=5;i++) {
		By itemBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItem_Input']");
		driver.findElement(itemBox).click();
		Thread.sleep(500);
		driver.findElement(itemBox).clear();
		Thread.sleep(500);
		driver.findElement(itemBox).sendKeys("DOLO");
		Thread.sleep(1000);
		
		List<WebElement>items=driver.findElements(By.xpath("//li[@class='rcbItem  rcbTemplate']"));
		Random random=new Random();
		int randomNum=random.nextInt(6);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOfAllElements(items.get(randomNum)));
		items.get(randomNum).click();
		Thread.sleep(4000);
	}	
		System.out.println("Test Executed Successfully");
	}	
}
