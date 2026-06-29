package pages_Inventory.inventory____Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P1_MiracleHIS {

	WebDriver driver;

	public P1_MiracleHIS(WebDriver driver) {

		this.driver = driver;
	}
	By username = By.xpath("//input[@id='txtUserID']");
	By password = By.xpath("//input[@id='txtPassword']");
	//By loginBtn = By.xpath("//input[@id='btnLogin']");
	By loginBtn=By.xpath("//input[@id='btnvalid']");
	
	By menuBtn = By.xpath("//span[contains(@class,'rspPaneTabText')]");
	By inventoryOption = By.xpath("(//*[contains(@align,'left')])[56]");
	By inventoryReports=By.xpath("//b[contains(text(),'Inventory Reports')]");
    By selectStore=By.xpath("(//input[contains(@type,'text')])[3]");
	By submitBtn=By.xpath("(//input[contains(@type,'submit')])[2]");

	
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	public void loginOnly(String user, String pass) throws InterruptedException {	
		driver.findElement(username).click();
		driver.findElement(username).sendKeys(user);
		Thread.sleep(1000);

		driver.findElement(password).click();
		driver.findElement(password).sendKeys(pass);
		Thread.sleep(1000);
		
		driver.findElement(password).sendKeys(Keys.ENTER);
		Thread.sleep(2000);

		JavascriptExecutor jsL = (JavascriptExecutor) driver;
		jsL.executeScript("window.scrollBy(0,300)");
		Thread.sleep(1000);
		driver.findElement(loginBtn).click();
	}
public void login_Inventory(String user, String pass) throws InterruptedException {
	driver.findElement(username).click();
	driver.findElement(username).sendKeys(user);
	Thread.sleep(1000);

	driver.findElement(password).click();
	driver.findElement(password).sendKeys(pass);
	Thread.sleep(1000);
	
	driver.findElement(password).sendKeys(Keys.ENTER);
	Thread.sleep(2000);

	JavascriptExecutor jsL = (JavascriptExecutor) driver;
	jsL.executeScript("window.scrollBy(0,300)");
	Thread.sleep(1000);
	driver.findElement(loginBtn).click();
//.................................Select Inventory.........................................

		driver.findElement(menuBtn).click();
		Thread.sleep(500);
	    wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(inventoryOption)));
		driver.findElement(inventoryOption).click();
		Thread.sleep(500);	
}

public void login_Inventory_changeStore(String user, String pass) throws InterruptedException {
	
	driver.findElement(username).click();
	driver.findElement(username).sendKeys(user);
	Thread.sleep(1000);

	driver.findElement(password).click();
	driver.findElement(password).sendKeys(pass);
	Thread.sleep(1000);
	
	driver.findElement(password).sendKeys(Keys.ENTER);
	Thread.sleep(2000);

	JavascriptExecutor jsL = (JavascriptExecutor) driver;
	jsL.executeScript("window.scrollBy(0,300)");
	Thread.sleep(1000);
	driver.findElement(loginBtn).click();
//.................................Select Inventory.........................................


	driver.findElement(menuBtn).click();
	Thread.sleep(500);
    wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(inventoryOption)));
	driver.findElement(inventoryOption).click();
	Thread.sleep(500);	
	
	
	//...............Select Store.....................................................................
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(selectStore)));
		Thread.sleep(500);
	     driver.findElement(selectStore).sendKeys("Medical Store");
		 Thread.sleep(500);
		 wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(submitBtn)));
		 //driver.findElement(selectStore).sendKeys(Keys.ENTER);	 	
		 driver.findElement(submitBtn).click();
		 Thread.sleep(2000);
	 }

public void selectPreferedStore(String store) throws InterruptedException {
	 WebDriverWait waitlog=new WebDriverWait(driver,Duration.ofSeconds(15));
	 waitlog.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectStore)));
	 driver.findElement(selectStore).sendKeys(store);
	 
	 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
	 Thread.sleep(1000);
	 driver.findElement(submitBtn).click();
	 Thread.sleep(2000);
}

}







