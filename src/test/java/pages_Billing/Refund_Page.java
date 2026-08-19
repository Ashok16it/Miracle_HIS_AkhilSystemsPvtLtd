package pages_Billing;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Refund_Page {
	
	WebDriver driver;
	public Refund_Page(WebDriver driver) {
		this.driver=driver;	
	}
	public void fillTheForm() throws InterruptedException {
		Thread.sleep(4000);
     By refund=By.xpath("(//span[contains(normalize-space(),'Refund')])[1]");
	 driver.findElement(refund).click();
	 Thread.sleep(2000);
	 By refundForArrow=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_ddlRefundType_Arrow']");
	 driver.findElement(refundForArrow).click();
	 Thread.sleep(1000);	
	 By selectAdvance=By.xpath("//li[contains(text(),'Advance')]");	
	 driver.findElement(selectAdvance).click();
	 Thread.sleep(2000);
	 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
	 By binocular=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnSearchBillNo']");
	 driver.findElement(binocular).click();
	 Thread.sleep(3000);
	 driver.switchTo().frame("RadWindowForNew");
	 By selectLink=By.xpath("(//a[@title='Select'])[1]");
	 driver.findElement(selectLink).click();	
	 driver.switchTo().defaultContent();	
	 Thread.sleep(3000);	
	 
	 By amountToBeRefunded=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtAmountToRefund']");
	 
//..............................................
	 String value=driver.findElement(amountToBeRefunded).getAttribute("value");
	 double currentValue=Double.parseDouble(value);
	 driver.findElement(amountToBeRefunded).clear();
	// driver.findElement(amountToBeRefunded).sendKeys(String.valueOf(currentValue/2));
	 driver.findElement(amountToBeRefunded).sendKeys("3000");
	 
	//....................................................................
	 
	 Thread.sleep(2000);
	 WebElement reasonDropdown=driver.findElement(By.id("ctl00_ContentPlaceHolder1_ddlRemarks"));
	 Select select=new Select(reasonDropdown);
	 select.selectByIndex(2);
	 Thread.sleep(1000);
	 By remark=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRemark']");	
	 driver.findElement(remark).sendKeys("Hi, This is Ashok Kumar");
	 Thread.sleep(1000);
	 By valueCheckBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_gvcheckList_ctl02_chkC']");
	 driver.findElement(valueCheckBox).click();
	 Thread.sleep(1000);
	 By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	 driver.findElement(saveBtn).click();
	 Thread.sleep(3000);
	 By printBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPrint']");
	 driver.findElement(printBtn).click();
	 Thread.sleep(1000);
	 wait.until(ExpectedConditions.alertIsPresent());
	 Thread.sleep(1000);	
	 Alert alert=driver.switchTo().alert();
	 alert.accept();
	System.out.println("Thank You. Refund has been Processed");	 
}
 }
