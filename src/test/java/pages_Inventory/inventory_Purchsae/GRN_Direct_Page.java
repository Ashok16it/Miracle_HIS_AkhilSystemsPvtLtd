package pages_Inventory.inventory_Purchsae;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GRN_Direct_Page {
  
	WebDriver driver;
	public GRN_Direct_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void fillTheForm() throws InterruptedException {
			
		Thread.sleep(2000);
		By supplier=By.xpath("(//input[contains(@type,'text')])[8]");
		driver.findElement(supplier).sendKeys("4 D ALPHA");
		Thread.sleep(1000);
        Random random=new Random();
        int ranNum=random.nextInt(4000,10000);
        String ranNumStr=String.valueOf(ranNum);
	
        By deleiveryOrderNum=By.xpath("(//input[contains(@type,'text')])[15]");
		driver.findElement(deleiveryOrderNum).sendKeys(ranNumStr);
		Thread.sleep(1000);
		By challanDate=By.xpath("(//input[contains(@type,'text')])[17]");
		driver.findElement(challanDate).sendKeys("22/05/2026");
		Thread.sleep(1000);	
		JavascriptExecutor js=(JavascriptExecutor)driver;	
    	js.executeScript("window.scrollBy(0,300)");
        
    	By invoiceNum=By.xpath("(//input[contains(@type,'text')])[18]");
		driver.findElement(invoiceNum).sendKeys(ranNumStr);
		//driver.findElement(billDate).sendKeys("22/05/2026");
		Thread.sleep(1000);
		By billAmount=By.xpath("(//input[contains(@type,'text')])[24]");
		driver.findElement(billAmount).sendKeys("8000");
		Thread.sleep(1000);
		By gateEntryNum=By.xpath("(//input[contains(@type,'text')])[25]");
		driver.findElement(gateEntryNum).sendKeys("ftf2");
		Thread.sleep(1000);
		By receivedBy=By.xpath("(//input[contains(@type,'text')])[26]");
		driver.findElement(receivedBy).sendKeys("Admin");
		Thread.sleep(1000);
		
    	js.executeScript("window.scrollBy(0,300)");
    	By remarkBox=By.xpath("//textarea[contains(@rows,'2')]");
		driver.findElement(remarkBox).sendKeys("Simple Easy and Smooth");
		Thread.sleep(1000);
		
		
		WebElement itemBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItem_Input']"));
		itemBox.sendKeys("dolo");
		Thread.sleep(1000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		By items=By.xpath("(//td[contains(normalize-space(),'DOLO 250MG/5ML SYRUP 1X60ML MICRO LABS LTD...-10309.5')])[1]");
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(items)));
		Thread.sleep(500);
		driver.findElement(items).click();
		Thread.sleep(3000);
		
		By batchIcon=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvItem_ctl02_ibtnBatch']");
		driver.findElement(batchIcon).click();
		Thread.sleep(2000);
		driver.switchTo().frame("RadWindowForNew");
		By BatchNoBox=By.xpath("//input[@id='gvBatch_ctl02_txtBatchNo']");
		driver.findElement(BatchNoBox).sendKeys("HGJkjH");
		Thread.sleep(1000);
		By ReceivedQuantity=By.xpath("//input[@id='gvBatch_ctl02_txtBoxTotalQty']");
		driver.findElement(ReceivedQuantity).clear();
		Thread.sleep(1000);	
		driver.findElement(ReceivedQuantity).sendKeys("10");
		Thread.sleep(500);
		driver.findElement(ReceivedQuantity).sendKeys(Keys.TAB);
		Thread.sleep(2000);
		
		 WebElement batchIcon2=driver.findElement(By.xpath("//input[@id='gvBatch_ctl02_lnkCharges']"));
	    batchIcon2.click();
		 Thread.sleep(1000);
		  //...................................................................  
		    driver.switchTo().frame("RadWindow1");
		    WebElement saveWindow=driver.findElement(By.xpath("//input[@id='btnCloseW']"));
		    saveWindow.click();
		    Thread.sleep(1000);	
		    driver.switchTo().defaultContent(); 
		    //.................................................................
		    driver.switchTo().frame("RadWindowForNew");
			WebElement proceedAll=driver.findElement(By.xpath("//input[@id='ibtnProceed']"));
			proceedAll.click();
			Thread.sleep(5000);
			driver.switchTo().defaultContent();	
		By saveB=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']");
		driver.findElement(saveB).click();	
		Thread.sleep(1000);
		Alert alert=driver.switchTo().alert();
		alert.accept();	
		Thread.sleep(2000);
		By postGrnBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveAndPost']");
		driver.findElement(postGrnBtn).click();
		Thread.sleep(1000);		
		By finalPrint=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPrint']");
		driver.findElement(finalPrint).click();
		Thread.sleep(4000);
	}		
}
