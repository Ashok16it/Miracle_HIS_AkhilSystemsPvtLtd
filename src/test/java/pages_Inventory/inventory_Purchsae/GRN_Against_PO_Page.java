package pages_Inventory.inventory_Purchsae;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GRN_Against_PO_Page {
WebDriver driver;

public GRN_Against_PO_Page(WebDriver driver) {
	this.driver=driver;
}
	public void fillTheForm_GRNAgainstPO() throws InterruptedException {
	Thread.sleep(2000); 
	//::::::::::::::::::::::::::::::::Next Page
	WebElement poNumLink=driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_lbtnSearchAllPO']"));
    WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(15));
    //wait.until(ExpectedConditions.elementToBeClickable(poNumLink));
	poNumLink.click();
	Thread.sleep(3000);	
	
	driver.switchTo().frame("RadWindowManager1");
	
	WebElement selectLink=driver.findElement(By.xpath("//a[contains(normalize-space(),'Select')]"));
	selectLink.click();	
	driver.switchTo().defaultContent();
	Thread.sleep(3000);
	WebElement batchIcon=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvItem_ctl02_ibtnBatch']"));
	batchIcon.click();                                
	Thread.sleep(2500);
		
	driver.switchTo().frame("RadWindowForNew");
	WebElement batchNumBox=driver.findElement(By.xpath("//input[@id='gvBatch_ctl02_txtBatchNo']"));
	batchNumBox.sendKeys("SDFEV324C");
    batchNumBox.sendKeys(Keys.ENTER);
    Thread.sleep(1000);
    WebElement batchIcon2=driver.findElement(By.xpath("//input[@id='gvBatch_ctl02_lnkCharges']"));
    batchIcon2.click();
    Thread.sleep(1000);
    
    driver.switchTo().frame("RadWindow1");
    WebElement saveWindow=driver.findElement(By.xpath("//input[@id='btnCloseW']"));
    saveWindow.click();
    Thread.sleep(1000);
    driver.switchTo().defaultContent(); 
    driver.switchTo().frame("RadWindowForNew");
	WebElement proceedAll=driver.findElement(By.xpath("//input[@id='ibtnProceed']"));
	proceedAll.click();
	Thread.sleep(3000);
	driver.switchTo().defaultContent();
	
	//::::::::::::Next Page::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::::
	
	JavascriptExecutor js4 =(JavascriptExecutor) driver;
	js4.executeScript("window.scrollBy(0,200)");
	Thread.sleep(1000);
	//............... Generating Random Numbers	

    Random random=new Random();
    int ranNum=random.nextInt(1000);
	    
	WebElement gateEntryN= driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtGatePassNo']"));
	String randumGate=String.valueOf(ranNum);
	gateEntryN.sendKeys(randumGate);
	Thread.sleep(1000);
	
	WebElement invoiceN=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtBillNo']"));
	invoiceN.sendKeys("wh2dsh"+ranNum);
	Thread.sleep(1000);
	
	WebElement deliveryOrderNum=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtChallanNO']"));
	deliveryOrderNum.sendKeys("hhghj"+ranNum);
	
    WebElement remarkB=driver.findElement(By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtNarration']"));
    remarkB.sendKeys("Hi, This is Ashok Kumar: ");
    Thread.sleep(2000);
    //....................
    
    WebElement challanCalender=driver.findElement(By.xpath("//a[@id='ctl00_ContentPlaceHolder1_dtChallanDate_popupButton']"));
    challanCalender.click();
    Thread.sleep(2000);
    
    String day = String.valueOf(LocalDate.now().getDayOfMonth()); // To Take The Today's Date
    WebElement dateSelect=driver.findElement(By.linkText(day));
    dateSelect.click();
    Thread.sleep(2000);
    
    js4.executeScript("window.scrollBy(0,-200)");
    Thread.sleep(1000);
    
    WebElement saveBtn3=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']"));
    saveBtn3.click();                               
    Thread.sleep(3000);
    //:::::::::::::::::::::::Alert:::::::::::::
    
    Alert alert=driver.switchTo().alert();
    alert.accept();
    Thread.sleep(3000);
     
    //:::::::::::::::::::::::::::::Next Page:::::::::::::::
    	
    WebElement postGrn=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveAndPost']"));
    postGrn.click();
    Thread.sleep(1000);
    
    Alert alert2=driver.switchTo().alert();
    alert2.accept();
    Thread.sleep(3000);
    
    WebElement printY=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnYes']"));
    printY.click();
    Thread.sleep(4000);
    WebElement closePrint=driver.findElement(By.xpath("//a[@title='Close']"));
    closePrint.click();
    Thread.sleep(1000);  
    System.out.println("Thank you All. ");    
    
    
	}
	
}


