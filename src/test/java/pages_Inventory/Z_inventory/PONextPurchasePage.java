package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class PONextPurchasePage {

	WebDriver driver;
	public PONextPurchasePage(WebDriver driver)
	{
		this.driver=driver;	
	}		
		
	By readPONumber=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']");
	By poNumberBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPONo']");
	By goBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPOGo']");
	By searchBtn=By.xpath("//*[@id='ctl00_ContentPlaceHolder1_btnSearchPO']");
	By printNo=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']");
	By printNo2= By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnNo']");	
	By selectBtn=By.xpath("(//a[contains(text(),'Select')])[1]");	
	
	By verifyBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnVerify']");
    By authorizedBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAuthorized']");
    By authorizedText=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblLabelInformation']");
	
    		
    public void verificationPage() throws InterruptedException {
    	Thread.sleep(1000);		
    	driver.findElement(printNo).click();
    	Thread.sleep(1000);	
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	String text=(String)js.executeScript("return arguments[0].textContent;",driver.findElement(readPONumber));
    	String poNumber=text.substring(text.length()-10);

    	System.out.println("PO Number from Screen"+poNumber);
    	    	Thread.sleep(3000);		
    		
    	driver.findElement(poNumberBox).sendKeys(poNumber);
    	//Thread.sleep(2000);
    	driver.findElement(poNumberBox).sendKeys(Keys.ENTER);
    	Thread.sleep(2000);
    	driver.findElement(goBtn).click();
    	Thread.sleep(5000);
    	driver.findElement(searchBtn).click();
    	Thread.sleep(3000);	
    	
    	driver.switchTo().frame("RadWindowForNew");
    	Thread.sleep(1000);
    	driver.findElement(selectBtn).click();
    	Thread.sleep(2000);
    	driver.switchTo().defaultContent();
    	Thread.sleep(2000);
    	driver.findElement(verifyBtn).click();
    	System.out.println("Text Verified:c");
    	Thread.sleep(3000);	
    			
    	
    	//Thread.sleep(3000);
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
   
		js2.executeScript("arguments[0].click();", driver.findElement(authorizedBtn));
    	driver.findElement(authorizedBtn).click();	
    	Thread.sleep(5000);		
    	String actualText=driver.findElement(authorizedText).getText();	
    	System.out.println("Authorisation Text :"+actualText);	
    	
    	SoftAssert softAssert=new SoftAssert();
    	softAssert.assertTrue(actualText.contains("Authorized"));
    	System.out.println("Successfully Authorised");
    	//driver.findElement(printNo2).click();
    	 		   	
    }
    
    public void purchaseOrderCreation() throws InterruptedException {
    	Thread.sleep(1000);	
    	driver.findElement(printNo).click();
    	Thread.sleep(1000);	
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	String text=(String)js.executeScript("return arguments[0].textContent;",driver.findElement(readPONumber));
    	System.out.println("PO Status:"+text);
    	
    	SoftAssert softAssert=new SoftAssert();
    	softAssert.assertTrue(text.contains("CH")); 	
    	
    }
    public void poAuthorisationWhenAlreadyCreated() throws InterruptedException {
    	Thread.sleep(1000);	
    	JavascriptExecutor js=(JavascriptExecutor)driver;
    	String text=(String)js.executeScript("return arguments[0].textContent;",driver.findElement(readPONumber));
    	String poNumber=text.substring(text.length()-10);

    	System.out.println("PO Number from Screen"+poNumber);
    	    	Thread.sleep(3000);		
    		
    	driver.findElement(poNumberBox).sendKeys(poNumber);
    	//Thread.sleep(2000);
    	driver.findElement(poNumberBox).sendKeys(Keys.ENTER);
    	Thread.sleep(2000);
    	driver.findElement(goBtn).click();
    	Thread.sleep(5000);
    	driver.findElement(searchBtn).click();
    	Thread.sleep(3000);	
    	
    	driver.switchTo().frame("RadWindowForNew");
    	Thread.sleep(1000);
    	driver.findElement(selectBtn).click();
    	Thread.sleep(2000);
    	driver.switchTo().defaultContent();
    	Thread.sleep(2000);
    	driver.findElement(verifyBtn).click();
    	System.out.println("Text Verified:c");
    	Thread.sleep(3000);	
    			
    	
    	//Thread.sleep(3000);
    	JavascriptExecutor js2 = (JavascriptExecutor) driver;
   
		js2.executeScript("arguments[0].click();", driver.findElement(authorizedBtn));
    	driver.findElement(authorizedBtn).click();	
    	Thread.sleep(5000);		
    	String actualText=driver.findElement(authorizedText).getText();	
    	System.out.println("Authorisation Status:"+actualText);	
    	
    	SoftAssert softAssert=new SoftAssert();
    	softAssert.assertTrue(actualText.contains("Authorized"));
    	System.out.println("Successfully Authorised");
    	//driver.findElement(printNo2).click();
    }   
    
}