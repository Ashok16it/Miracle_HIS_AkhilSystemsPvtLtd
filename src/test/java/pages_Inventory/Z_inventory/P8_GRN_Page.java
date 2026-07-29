package pages_Inventory.Z_inventory;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class P8_GRN_Page {

	WebDriver driver;
	
	public P8_GRN_Page(WebDriver driver){
		
		this.driver=driver;
	}	
	
	
	By supplier=By.xpath("(//input[contains(@type,'text')])[8]");
	By grnDate=By.xpath("(//input[contains(@type,'text')])[7]");
	By deleiveryOrderNum=By.xpath("(//input[contains(@type,'text')])[15]");
	By challanDate=By.xpath("(//input[contains(@type,'text')])[17]");	
	By invoiceNum=By.xpath("(//input[contains(@type,'text')])[18]");
	By billDate=By.xpath("(//input[contains(@type,'text')])[23]");
	By billAmount=By.xpath("(//input[contains(@type,'text')])[24]");
	By gateEntryNum=By.xpath("(//input[contains(@type,'text')])[25]");
	By receivedBy=By.xpath("(//input[contains(@type,'text')])[26]");
	By remarkBox=By.xpath("//textarea[contains(@rows,'2')]");
	By totalAmount=By.xpath("//input[contains(@title,'Total Amount ')]");	
	By saveBtn=By.xpath("//input[contains(@value,'Save')]");
	By postGrnBtn=By.xpath("//input[contains(@value,'Post')]");
	
	public void grnAgainstExistingPO() throws InterruptedException {
		Thread.sleep(3000); 

	WebElement purchaseMenu=driver.findElement(By.xpath("//a[contains(@class,'rmRootLink')]//span[contains(text(),'Purchase')]"));
	Actions action4=new Actions(driver);
	action4.moveToElement(purchaseMenu).perform();
	Thread.sleep(1000);
	
	WebElement GRNo=driver.findElement(By.xpath("//span[contains(text(),'GRN (Good Receipt Notes)')]"));
	GRNo.click();
	Thread.sleep(2000);
	//::::::::::::::::::::::::::::::::Next Page
	WebElement poNumLink=driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSearchAllPO']"));
	poNumLink.click();
	Thread.sleep(3000);
	
	driver.switchTo().frame("RadWindowManager1");
	
	WebElement selectSupplierDropdown=driver.findElement(By.xpath("//input[@id='ddlSupplier_Input']"));
	selectSupplierDropdown.click();
	Thread.sleep(2000);
	List<WebElement> supplier=driver.findElements(By.xpath("//li[@class='rcbItem ']"));
	supplier.get(2).click();
	Thread.sleep(3000);
	
	WebElement selectLink=driver.findElement(By.xpath("(//a[contains(text(),'Select')])[2]"));
	selectLink.click();	
	Thread.sleep(1000);
	driver.switchTo().defaultContent();
	
	Thread.sleep(2000);
	WebElement batchIcon=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvItem_ctl02_ibtnBatch']"));
	batchIcon.click();
	Thread.sleep(4000);
	
	driver.switchTo().frame("RadWindowForNew");
	WebElement batchNumBox=driver.findElement(By.xpath("(//input[@class='Textbox'])[6]"));
	batchNumBox.sendKeys("SDFEV324C");
    batchNumBox.sendKeys(Keys.ENTER);
    Thread.sleep(1000);
    WebElement receivedQuantity=driver.findElement(By.xpath("//input[@id='gvBatch_ctl02_txtBoxTotalQty']"));
    receivedQuantity.sendKeys("100");
    receivedQuantity.sendKeys(Keys.ENTER);
	
	Thread.sleep(4000);

	//WebElement expiryDate=driver.findElement(By.xpath("//span[@id='gvBatch_ctl02_dtExpiryDate_dateInput_display']"));
	//expiryDate.sendKeys("26/08/2029");
	//expiryDate.sendKeys(Keys.ENTER);

	
	WebElement proceedAll=driver.findElement(By.xpath("//input[@id='ibtnProceed']"));
	proceedAll.click();
	Thread.sleep(3000);
	
	//::::::::::::Next Page::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
	
	JavascriptExecutor js4 =(JavascriptExecutor) driver;
	js4.executeScript("window.scrollBy(0,200)");
	Thread.sleep(1000);
	//............... Generating Random Numbers	

	   String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
	        Random random = new Random();
	        StringBuilder sb = new StringBuilder();

	        for (int i = 0; i < 3; i++) {
	            sb.append(chars.charAt(random.nextInt(chars.length())));
	        }
	    
	WebElement gateEntryNum= driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtGatePassNo']"));
	gateEntryNum.sendKeys(sb);
	Thread.sleep(1000);
	
	WebElement invoiceNum=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtBillNo']"));
	invoiceNum.sendKeys("wh2e7ddsh");
	Thread.sleep(1000);
	
	WebElement deliveryOrderNum=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtChallanNO']"));
	deliveryOrderNum.sendKeys("hhgjghj");
	
    WebElement remarkBox=driver.findElement(By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtNarration']"));
    remarkBox.sendKeys("shgjssggg hbjh hkhk ");
    Thread.sleep(2000);
    //....................
    
    WebElement challanCalender=driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_dtChallanDate_popupButton']"));
    challanCalender.click();
    Thread.sleep(2000);
    WebElement dateSelect=driver.findElement(By.linkText("5"));
    dateSelect.click();
    Thread.sleep(4000);
    
    
    
    WebElement billDateCalender = driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_dtBillDate_popupButton']"));
    //billDateCalender.click();
    Thread.sleep(2000);
    WebElement billDateSelect=driver.findElement(By.linkText("5"));
  //  billDateSelect.click();
    Thread.sleep(4000);
    
    js4.executeScript("window.scrollBy(0,-200)");
    Thread.sleep(1000);
    
    //WebElement challandate=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_dtChallanDate_dateInput_display']"));
    //js.executeScript("arguments[0].value = arguments[1];", challandate,"04/06/2026");
   // challandate.sendKeys(Keys.ENTER);
    
    WebElement saveBtn3=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']"));
    saveBtn3.click();
    Thread.sleep(3000);
    //:::::::::::::::::::::::Alert:::::::::::::
    
    Alert alert=driver.switchTo().alert();
    alert.accept();
    Thread.sleep(3000);
    
    WebElement printNo4=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnCancel']"));
    printNo4.click();
    Thread.sleep(2000);
    
   // WebElement grnNum=driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSearchAllGRN']"));
   // grnNum.click();
    
    //:::::::::::::::::::::::::::::Next Page:::::::::::::::
    	
   // WebElement select4=driver.findElement(By.xpath("(//a[contains(text(),'Select')])[1]"));
    //select4.click();
    //Thread.sleep(2000);
    
    WebElement postGrn=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveAndPost']"));
    postGrn.click();
    Thread.sleep(1000);
    
    Alert alert2=driver.switchTo().alert();
    alert2.accept();
    Thread.sleep(3000);
    
    WebElement printYes=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnYes']"));
    printYes.click();
    Thread.sleep(4000);
    
    System.out.println("Thank you All. ");    
    
    
}


	public void postGRN() throws InterruptedException {
		Thread.sleep(2000);
		driver.findElement(supplier).sendKeys("4 D ALPHA");
		Thread.sleep(1000);
		driver.findElement(deleiveryOrderNum).sendKeys("123456");
		Thread.sleep(1000);
		driver.findElement(challanDate).sendKeys("22/05/2026");
		Thread.sleep(1000);
		JavascriptExecutor js=(JavascriptExecutor)driver;	
    	js.executeScript("window.scrollBy(0,300)");
    
		driver.findElement(invoiceNum).sendKeys("123");
		//driver.findElement(billDate).sendKeys("22/05/2026");
		Thread.sleep(1000);
		driver.findElement(billAmount).sendKeys("8000");
		Thread.sleep(1000);
		driver.findElement(gateEntryNum).sendKeys("4");
		Thread.sleep(1000);
		driver.findElement(receivedBy).sendKeys("Admin");
		Thread.sleep(1000);
		
    	js.executeScript("window.scrollBy(0,300)");
		driver.findElement(remarkBox).sendKeys("Simple Easy and Smooth");
		Thread.sleep(1000);
		
		driver.findElement(totalAmount).sendKeys("8000");
		Thread.sleep(2000);
		
		js.executeScript("window.scrollTo(0,0)");
		driver.findElement(saveBtn).click();
		Thread.sleep(2000);
		driver.findElement(postGrnBtn).click();
		Thread.sleep(1000);
			
	}	
	
	
	
}
