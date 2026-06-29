package pages_Inventory.inventory_Utility;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ItemWise_Stock_Page {
WebDriver driver;
 public ItemWise_Stock_Page(WebDriver driver) {
	 this.driver=driver;
 }
 public void fillUpTheForm() throws InterruptedException {
	 By itemSearch=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_cboItem_cboItem_Input']");
	 driver.findElement(itemSearch).click();
	 Thread.sleep(500);
	 driver.findElement(itemSearch).sendKeys("do");
	 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	 
	 Random random = new Random();
     int randomNum = random.nextInt(6); // 0 to 5
     
	 List<WebElement> items=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
	 wait.until(ExpectedConditions.visibilityOfAllElements(items.get(randomNum)));
	 items.get(randomNum).click();
	 Thread.sleep(3000);
//..................................................................................... 
	 for(int i=1;i<=4;i++) {
		 driver.findElement(itemSearch).click();
		 driver.findElement(itemSearch).clear();	 
		 Thread.sleep(1000);
		 driver.findElement(itemSearch).sendKeys("do"); 
		 Random random1 = new Random(); 
		 int randNum=random1.nextInt(6);
		 List<WebElement> items1=driver.findElements(By.xpath("//li[@class='rcbItem  rcbTemplate']"));
		 wait.until(ExpectedConditions.visibilityOfAllElements(items1.get(randNum)));
		 items1.get(randNum).click();
		 Thread.sleep(4000);
	 }
 
 
 
 
 }
 
 
}
