package pages_Inventory.inventory_Purchsae;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class Purchase_Order_Page {

	WebDriver driver;

	public Purchase_Order_Page(WebDriver driver) {
		this.driver = driver;
	}

	public void fillTheForm() throws InterruptedException {
		Thread.sleep(1000);
		By supplier = By.xpath("(//input[contains(@class,'rcbInput')])[2]");
		By supplierName = By.xpath("(//*[contains(text(),'07AGJPS0870M1ZV')])[1]");
		By addBtn = By.xpath("(//*[@id='ctl00_ContentPlaceHolder1_btnAddNewItem'])[1]");
		Thread.sleep(1000);	

		driver.findElement(supplier).sendKeys("AHUJASONS SURGICALS");
		Thread.sleep(500);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addBtn)));
		driver.findElement(addBtn).click();
//......................................................................................................
		//By itemName = By.xpath("(//input[@type='text' and contains(@name,'cboItem$cboItem')])[1]");
		
		//
		By addToLists = By.xpath("//input[@id='btnAddToLists']");
		By saveBtn = By.xpath("(//input[@id='btnSave'])[1]");
		By save2Btn = By.xpath("//input[contains(@value,'Save')]");

		System.out.println("driver reached PO Item Details Page for Second Times");
		driver.switchTo().frame("RadWindowForNew");

		// finding element inside iframe
		WebElement el = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@name,'cboItem$cboItem')]")));
		Thread.sleep(1000);
		el.click();
		el.clear();
		Thread.sleep(1000);
		el.sendKeys("dolo");
		// ................ Experimenting with random medicines-----------
		/*
		 * List<WebElement> medicines=driver.findElements(By.
		 * xpath("//li[contains(@class,'rcbItem  rcbTemplate')]")); Random random=new
		 * Random(); int ranNum=random.nextInt(6);
		 * wait.until(ExpectedConditions.visibilityOfAllElements(medicines.get(ranNum)))
		 * ; Thread.sleep(500); medicines.get(ranNum).click(); Thread.sleep(1000);
		 * 
		 * driver.findElement(quantity).sendKeys("100");
		 * driver.findElement(quantity).sendKeys(Keys.ENTER); Thread.sleep(1000);
		 * 
		 * WebElement rateBox= driver.findElement(By.xpath("//input[@id='txtRate']"));
		 * String currentValue = rateBox.getAttribute("value"); if (currentValue == null
		 * || currentValue.trim().isEmpty()) { rateBox.sendKeys("30"); }
		 * 
		 * WebElement mrpBox= driver.findElement(By.xpath("//input[@id='txtMRP']"));
		 * String currentmrp = rateBox.getAttribute("value"); if (currentValue == null
		 * || currentmrp.trim().isEmpty()) { mrpBox.sendKeys("40"); }
		 */
//..........................................................	
		By itemSelect = By.xpath("//*[contains(text(),' DOLO, 1250MG+0.25MCG+45MG, TABL, ABBO')]");
		 wait.until(ExpectedConditions.visibilityOf(driver.findElement(itemSelect)));
		 Thread.sleep(500);
		 Actions action=new Actions(driver);
		 action.moveToElement(driver.findElement(itemSelect));	
		 driver.findElement(itemSelect).click();
		 
		 Thread.sleep(1500);
		 By quantity = By.xpath("(//input[contains(@id,'txtQty')])[1]");
		 wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(quantity)));
		 driver.findElement(quantity).sendKeys("100");
		 driver.findElement(quantity).sendKeys(Keys.ENTER);
		 Thread.sleep(1000);
		 
		 wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(addToLists)));
		 driver.findElement(addToLists).click();
		 Thread.sleep(3000);// Mandatory Sleep
		 wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(saveBtn)));
		driver.findElement(saveBtn).click();
		driver.switchTo().defaultContent();
		// Next Page
		// ////////////////////////////////////////////////////////////////////////////////////
		System.out.println("Second Save Page");
		WebElement viewGrid=driver.findElement(By.xpath("(//td[contains(normalize-space(),'1') and contains(@align,'right')])[1]"));
		wait.until(ExpectedConditions.visibilityOf(viewGrid));
		Thread.sleep(1000);
		driver.findElement(save2Btn).click();
		wait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(500);
		Alert alert2 = driver.switchTo().alert();
		alert2.accept();
//..................................................................................................
		By readPONumber=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']");
		By poNumberBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPONo']");
		By goBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPOGo']");
		By searchBtn=By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearchPO']");
		By printNo=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']");
		By printNo2= By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']");	
		By selectBtn=By.xpath("(//a[contains(text(),'Select')])[1]");	
		
		By verifyBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnVerify']");
	    By authorizedBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAuthorized']");
	  
		
		Thread.sleep(1000);		
    	driver.findElement(printNo).click();
    	Thread.sleep(1000);	
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	String text=(String)js.executeScript("return arguments[0].textContent;",driver.findElement(readPONumber));
    	String poNumber=text.substring(text.length()-10);

    	System.out.println("PO Number from Screen"+poNumber);
    	Thread.sleep(1000);  		
    	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(poNumberBox)));	
    	driver.findElement(poNumberBox).sendKeys(poNumber);
    	driver.findElement(poNumberBox).sendKeys(Keys.ENTER);
    	Thread.sleep(500);	
    	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(goBtn)));
    	driver.findElement(goBtn).click();
    	Thread.sleep(500);	
    	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(searchBtn)));
    	driver.findElement(searchBtn).click();
    	Thread.sleep(1000);	
    	
    	driver.switchTo().frame("RadWindowForNew");
    	Thread.sleep(500);	
    	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(selectBtn)));
    	driver.findElement(selectBtn).click();
    	Thread.sleep(2000);
    	driver.switchTo().defaultContent();
    	Thread.sleep(500);	
    	WebElement gridView2=driver.findElement(By.xpath("(//td[contains(normalize-space(),'1') and contains(@align,'right')])[1]"));
    	wait.until(ExpectedConditions.visibilityOf(gridView2));
    	Thread.sleep(500);
    	driver.findElement(verifyBtn).click();
    	System.out.println("Text Verified:c");
    	Thread.sleep(3000);	
    	//Thread.sleep(3000);
    	JavascriptExecutor js2 = (JavascriptExecutor)driver;	
		js2.executeScript("arguments[0].click();",
		driver.findElement(authorizedBtn));
    	driver.findElement(authorizedBtn).click();	
    	Thread.sleep(3000);	
        By authorizedText=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblLabelInformation']");
    	
        wait.until(ExpectedConditions.textToBe(authorizedText, "Authorized"));
    	String actualText=driver.findElement(authorizedText).getText();	
    	System.out.println("Authorisation Text :"+actualText);	
    	
    	SoftAssert softAssert=new SoftAssert();
    	softAssert.assertTrue(actualText.contains("Authorized"));
    	System.out.println("Successfully Authorised");
    	//driver.findElement(printNo2).click();

	}
}
