package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class PA12_OpeningBalance {

	public WebDriver driver;
	public PA12_OpeningBalance(WebDriver driver) {
		this.driver=driver;
	}
	
	public void openingBalanceForm() throws InterruptedException {
		
		By selectStore=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlStore_Input']");
	    By proceedBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']");
		 	 
			 driver.findElement(selectStore).sendKeys("Medical Store");
			 
			 //driver.findElement(selectStore).sendKeys(Keys.ENTER);
			 Thread.sleep(1000);
			 driver.findElement(proceedBtn).click();
			 Thread.sleep(2000);
			 
			P2_DashboardPage dbp=new P2_DashboardPage(driver);
			dbp.selectMenuBtn();
			 
		By openingBalanceMainMenu=By.xpath("//a[contains(text(),'Opening Bal./Adj.')]");
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(openingBalanceMainMenu));
		Thread.sleep(1000);
			
		driver.findElement(openingBalanceMainMenu).click();
		Thread.sleep(2000);
		
		By opeBalToggle=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_rbOpening']");
		driver.findElement(opeBalToggle).click();	
		Thread.sleep(2000);
		
		By itemNameBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItemName_Input']");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(itemNameBox)));
		driver.findElement(itemNameBox).click();
		Thread.sleep(3000);
		driver.findElement(itemNameBox).sendKeys("dolo");
		Thread.sleep(6000);
		
		List<WebElement> itemOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem ')]"));
		//wait.until(ExpectedConditions.invisibilityOfAllElements(itemOptions));
		//Random random = new Random();
		//int randomNum = random.nextInt(6) + 1;	
		itemOptions.get(1).click();	
		Thread.sleep(2000);
		
		By rateBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIRate']");
		driver.findElement(rateBox).sendKeys("50");
		Thread.sleep(2000);
		
		By mrpBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIMRP']");
		driver.findElement(mrpBox).sendKeys("84");
		Thread.sleep(2000);
		
		By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIQuantity']");
		driver.findElement(quantityBox).sendKeys("30");
		Thread.sleep(1000);
		
		By reasonBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlReason_Input']");
		driver.findElement(reasonBox).click();
		Thread.sleep(2000);
		
		
		By reasonSelect=By.xpath("//li[contains(text(),'Damage 10 per')]");
		driver.findElement(reasonSelect).click();
		Thread.sleep(2000);
		
		By batchNum=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtBatch']");
		driver.findElement(batchNum).sendKeys("232");
		Thread.sleep(2000);
		
		By remarkbox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRemark']");
		driver.findElement(remarkbox).sendKeys("Hi This is Ashok Kr.");
		Thread.sleep(2000);
		
		//By expiryDate =By.xpath("//span[@id='ctl00_ContentPlaceHolder1_radIExpiryDate_dateInput_display']");
		//wait.until(ExpectedConditions.elementToBeClickable(expiryDate));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript(
		    "document.getElementById('ctl00_ContentPlaceHolder1_radIExpiryDate_dateInput_display').innerText='02/06/2028';");
		Thread.sleep(2000);
		By addTolistbtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAdd']");
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addTolistbtn)));
		driver.findElement(addTolistbtn).click();
		Thread.sleep(5000);
		
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		
		Alert alert=driver.switchTo().alert();
		alert.accept();
		Thread.sleep(2000);
		
		String text=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMsg']")).getText();
		System.out.println("Final Text : "+text);
		SoftAssert softAssert=new SoftAssert();
		softAssert.assertTrue(text.contains("Saved"));
		System.out.println("Record Saved Successfully: Thank You");
		
	
	}
	public void openingBalanceAfterSelectStore() throws InterruptedException {
		P2_DashboardPage dbp=new P2_DashboardPage(driver);
		dbp.selectMenuBtn();
		 
	By openingBalanceMainMenu=By.xpath("//a[contains(text(),'Opening Bal./Adj.')]");
	Actions action=new Actions(driver);
	action.moveToElement(driver.findElement(openingBalanceMainMenu));
	Thread.sleep(1000);
		
	driver.findElement(openingBalanceMainMenu).click();
	Thread.sleep(2000);
	
	By opeBalToggle=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_rbOpening']");
	driver.findElement(opeBalToggle).click();	
	Thread.sleep(2000);
	
	By itemNameBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItemName_Input']");
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(itemNameBox)));
	driver.findElement(itemNameBox).click();
	Thread.sleep(3000);
	driver.findElement(itemNameBox).sendKeys("dolo");
	Thread.sleep(6000);
	
	List<WebElement> itemOptions=driver.findElements(By.xpath("//li[contains(@class,'rcbItem ')]"));
	//wait.until(ExpectedConditions.invisibilityOfAllElements(itemOptions));
	//Random random = new Random();
	//int randomNum = random.nextInt(6) + 1;	
	itemOptions.get(1).click();	
	Thread.sleep(2000);
	
	By rateBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIRate']");
	driver.findElement(rateBox).sendKeys("50");
	Thread.sleep(2000);
	
	By mrpBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIMRP']");
	driver.findElement(mrpBox).sendKeys("84");
	Thread.sleep(2000);
	
	By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIQuantity']");
	driver.findElement(quantityBox).sendKeys("30");
	Thread.sleep(1000);
	
	By reasonBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlReason_Input']");
	driver.findElement(reasonBox).click();
	Thread.sleep(2000);
	
	
	By reasonSelect=By.xpath("//li[contains(text(),'Damage 10 per')]");
	driver.findElement(reasonSelect).click();
	Thread.sleep(2000);
	
	By batchNum=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtBatch']");
	driver.findElement(batchNum).sendKeys("232");
	Thread.sleep(2000);
	
	By remarkbox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRemark']");
	driver.findElement(remarkbox).sendKeys("Hi This is Ashok Kr.");
	Thread.sleep(2000);
	
	//By expiryDate =By.xpath("//span[@id='ctl00_ContentPlaceHolder1_radIExpiryDate_dateInput_display']");
	//wait.until(ExpectedConditions.elementToBeClickable(expiryDate));
	
	JavascriptExecutor js = (JavascriptExecutor) driver;
	js.executeScript(
	    "document.getElementById('ctl00_ContentPlaceHolder1_radIExpiryDate_dateInput_display').innerText='02/06/2028';");
	Thread.sleep(2000);
	By addTolistbtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAdd']");
	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addTolistbtn)));
	driver.findElement(addTolistbtn).click();
	Thread.sleep(5000);
	
	By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	driver.findElement(saveBtn).click();
	Thread.sleep(2000);
	
	Alert alert=driver.switchTo().alert();
	alert.accept();
	Thread.sleep(2000);
	
	String text=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMsg']")).getText();
	System.out.println("Final Text : "+text);
	SoftAssert softAssert=new SoftAssert();
	softAssert.assertTrue(text.contains("Saved"));
	System.out.println("Record Saved Successfully: Thank You");

	
	
}

	}
	

