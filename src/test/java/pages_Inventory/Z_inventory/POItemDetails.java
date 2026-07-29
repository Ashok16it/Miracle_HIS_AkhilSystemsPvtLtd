	package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;	

public class POItemDetails {

	WebDriver driver;	
	public POItemDetails(WebDriver driver) {
		this.driver=driver;
	}	
		By itemName=By.xpath("(//input[@type='text' and contains(@name,'cboItem$cboItem')])[1]");
		By itemSelect=By.xpath("//*[contains(text(),' DOLO, 1250MG+0.25MCG+45MG, TABL, ABBO')]");
		By quantity=By.xpath("(//input[contains(@id,'txtQty')])[1]");

		By addToLists=By.xpath("//input[@id='btnAddToLists']");	
		By saveBtn=By.xpath("(//input[@id='btnSave'])[1]");
		
		By save2Btn=By.xpath("//input[contains(@value,'Save')]");	
				
	public void onlySave() throws InterruptedException {		
		Thread.sleep(1000);	
		System.out.println("driver reached PO Item Details Page");	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));		
		// switch to iframe using name
		driver.switchTo().frame("RadWindowForNew");
		
		// finding element inside iframe
		WebElement el = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//input[contains(@name,'cboItem$cboItem')]")));
		el.click();
		el.clear();
		el.sendKeys("dolo");
		
		Thread.sleep(6000);	
		Actions action=new Actions(driver);	
		action.moveToElement(driver.findElement(itemSelect));
		driver.findElement(itemSelect).click();
		Thread.sleep(2000);
		driver.findElement(addToLists).click();

         Thread.sleep(3000);				
		driver.findElement(quantity).sendKeys("100");	
		Thread.sleep(5000);				
		

		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", driver.findElement(saveBtn));
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		//WebElement print=driver.findElement(By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnPrint']"));
		//print.click();
		Thread.sleep(2000);	
		//WebElement npPrint=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']"));
		
		Thread.sleep(2000);			
	}
	public void addAndSave() throws InterruptedException {
		
		System.out.println("driver reached PO Item Details Page for Second Times");	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));	
			
		// switch to iframe using name	
		driver.switchTo().frame("RadWindowForNew");

		// finding element inside iframe	
		WebElement el = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//input[contains(@name,'cboItem$cboItem')]")));
		Thread.sleep(1000);
		el.click();
		el.clear();
		Thread.sleep(1000);
		el.sendKeys("dolo");	// Second Time
	
		Thread.sleep(6000);	
		Actions action=new Actions(driver);		
		action.moveToElement(driver.findElement(itemSelect));
		driver.findElement(itemSelect).click();	
		
         Thread.sleep(3000);				
		driver.findElement(quantity).sendKeys("100");	
		driver.findElement(quantity).sendKeys(Keys.ENTER);	
		
		Thread.sleep(3000);	
			
		driver.findElement(addToLists).click();	
		Thread.sleep(5000);	
		
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
			
		
		driver.switchTo().defaultContent();
		Thread.sleep(1000);
			
		// Next Page ////////////////////////////////////////////////////////////////////////////////////
		System.out.println("Second Save Page");	
		//WebElement savedLink=driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvItems_ctl02_lnkItemName"));
		//wait.until(ExpectedConditions.invisibilityOf(savedLink));
		Thread.sleep(2000);
		driver.findElement(save2Btn).click();			
		Thread.sleep(3000);
		
		Alert alert2=driver.switchTo().alert();		
		alert2.accept();	
				
							
	}	
	
public void addAndSaveRepeat() throws InterruptedException {
		
		System.out.println("driver reached PO Item Details Page for Second Times");	
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));	
			
		// switch to iframe using name	
		driver.switchTo().frame("RadWindowForNew");
		// finding element inside iframe
		
		for(int i=0;i<=3;i++) {
		WebElement el = wait.until( ExpectedConditions.elementToBeClickable( By.xpath("//input[contains(@name,'cboItem$cboItem')]")));
		Thread.sleep(1000);
		el.click();
		el.clear();
		Thread.sleep(1000);
		el.sendKeys("dolo");	// Second Time
		Thread.sleep(6000);	
		By searchOptionsLink = By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]");
		List<WebElement> sOptions = driver.findElements(searchOptionsLink);
		
		sOptions.get(i).click();
		
		//Actions action=new Actions(driver);		
		//action.moveToElement(driver.findElement(itemSelect));
		//driver.findElement(itemSelect).click();	
		
         Thread.sleep(3000);		
         By rateBox=By.xpath("//input[@id='txtRate']");
 		driver.findElement(rateBox).clear();
 		driver.findElement(rateBox).sendKeys("100");
 		Thread.sleep(2000);
		driver.findElement(quantity).sendKeys("100");	
		driver.findElement(quantity).sendKeys(Keys.ENTER);	
		
		Thread.sleep(3000);	
			
		driver.findElement(addToLists).click();	
		Thread.sleep(5000);	
		}
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
			
		
		driver.switchTo().defaultContent();
		Thread.sleep(1000);
			
		// Next Page ////////////////////////////////////////////////////////////////////////////////////
		System.out.println("Second Save Page");	
		//WebElement savedLink=driver.findElement(By.id("ctl00_ContentPlaceHolder1_gvItems_ctl02_lnkItemName"));
		//wait.until(ExpectedConditions.invisibilityOf(savedLink));
		Thread.sleep(2000);
		driver.findElement(save2Btn).click();			
		Thread.sleep(3000);
		
		Alert alert2=driver.switchTo().alert();		
		alert2.accept();	
				
							
	}		
}
