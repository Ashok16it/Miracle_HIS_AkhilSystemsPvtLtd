package pages_Billing.Advance_Collection;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OPD_Original_Advance_Partial_Page {

	WebDriver driver;
	
	public OPD_Original_Advance_Partial_Page(WebDriver driver){	
		this.driver=driver;
	}

	public void advanceThroughDifferentMode() throws InterruptedException {
		
		 Thread.sleep(2000);
			By advanceCollectionHead=By.xpath("(//a[contains(normalize-space(),'Advance Collection')])[2]");
			driver.findElement(advanceCollectionHead).click();
			Thread.sleep(2000); 
			By binocular=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnFind']");
			driver.findElement(binocular).click();		
			Thread.sleep(2000);
			driver.switchTo().frame("RadWindow1");
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			By selectLink=By.xpath("(//a[contains(normalize-space(),'Select')])[1]");
			wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(selectLink));
			Thread.sleep(1000);
			driver.findElement(selectLink).click();
			driver.switchTo().defaultContent();
			Thread.sleep(4000);
			By advHeadArrow=By.xpath("//a[@id='ctl00_ContentPlaceHolder1_ddlAdvanceHead_Arrow']");
			driver.findElement(advHeadArrow).click();	
			Thread.sleep(1000);
			By opdAdvanceCollection=By.xpath("//li[contains(normalize-space(),'OPD Advance Collection')]");
			driver.findElement(opdAdvanceCollection).click();
			Thread.sleep(2000);
			By amountAdvance=By.xpath("//input[contains(@id,'_txtNetAmount')]");
			driver.findElement(amountAdvance).clear();
			driver.findElement(amountAdvance).sendKeys("500");
			Thread.sleep(2000);
			By remark= By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemarks']");
			driver.findElement(remark).sendKeys("Hi,This is Ashok Kumar.You are watching the Automation Testing Of Advance Collection.Thank You");
			Thread.sleep(1000);
			
			//......................First Mode Of Payment : Online Mode............
			
			By amountbox=By.xpath("//input[contains(@id,'_txtAmount')]");
			By modeArrow=By.xpath("//select[contains(@id,'_ddlMode')]");
			driver.findElement(amountbox).clear();
			driver.findElement(amountbox).sendKeys("100");
			By creditCard=By.xpath("//option[contains(normalize-space(),'Credit Card')]");
			By debitCard=By.xpath("//option[contains(normalize-space(),'Debit Card')]");
			By onlinePayment=By.xpath("//option[contains(normalize-space(),'ONLINE PAYMENT')]");
			By bankNameBox=By.xpath("//select[contains(@id,'_ddlBankName')]");
			By bankOptions=By.xpath("//option[contains(normalize-space(),'ALAHABAD BANK')]");
			By beneficiaryBox=By.xpath("//select[contains(@id,'_ddlClientBankName')]");
			By beneficiaryOption=By.xpath("(//select[contains(normalize-space(),'HDFC')])[2]");
			By referenceNumBox=By.xpath("//input[contains(@id,'_txtChequeNo')]");
			By cardHolderName=By.xpath("//input[contains(@id,'_txtDescription')]");
			By addRow=By.xpath("//a[contains(@id,'_lnkAddRow')]");
			Random random=new Random();
			
			driver.findElement(modeArrow).click();
			Thread.sleep(1000);
			driver.findElement(onlinePayment).click();Thread.sleep(5000);
			driver.findElement(amountbox).clear();
			driver.findElement(amountbox).sendKeys("300");Thread.sleep(2000);
			driver.findElement(bankNameBox).click();Thread.sleep(2000);
			driver.findElement(bankOptions).click();Thread.sleep(2000);
			driver.findElement(beneficiaryBox).click();Thread.sleep(3000);
			driver.findElement(beneficiaryOption).click();Thread.sleep(2000);
			driver.findElement(referenceNumBox).sendKeys("AKAK"+random.nextInt(10000,99999));Thread.sleep(2000);
			driver.findElement(cardHolderName).sendKeys("Mr. Ashok"+random.nextInt(10000, 99999));Thread.sleep(2000);
			Thread.sleep(2000);
			driver.findElement(addRow).click();
			Thread.sleep(4000);
		//.........................Second Mode of Payment: Credit Card..............
			
			
			By modeArrow2=By.xpath("(//select[contains(@id,'_ddlMode')])[2]");
			driver.findElement(modeArrow2).click();
			Thread.sleep(1000);
			
			By creditCard2=By.xpath("//option[contains(normalize-space(),'Credit Card')]");
			driver.findElement(creditCard2).click();Thread.sleep(5000);
			
			By amountbox2=By.xpath("(//input[contains(@id,'_txtAmount')])[2]");
			driver.findElement(amountbox2).clear();
			driver.findElement(amountbox2).sendKeys("50");
			
	
			By bankNameCreditCard=By.xpath("//select[contains(@id,'_ddlCreditCard')]");
			driver.findElement(bankNameCreditCard).click();Thread.sleep(2000);
				
			By bankOptions2=By.xpath("//option[contains(normalize-space(),'AJANTA URBAN BANK')]");
			driver.findElement(bankOptions2).click();Thread.sleep(2000);
			
			By beneficiaryBox2=By.xpath("(//select[contains(@id,'_ddlClientBankName')])[2]");
			driver.findElement(beneficiaryBox2).click();Thread.sleep(2000);
			
			/*
			 * By beneficiaryOption=By.
			 * xpath("(//select[contains(normalize-space(),'Canara Bank')])[3]"); By
			 * referenceNumBox=By.xpath("//input[contains(@id,'_txtChequeNo')]"); By
			 * cardHolderName=By.xpath("//input[contains(@id,'_txtDescription')]"); By
			 * addRow=By.xpath("//a[contains(@id,'_lnkAddRow')]"); Random ran
			 *dom=new Random();
			 */
			
			
			
			driver.findElement(amountbox).clear();
			driver.findElement(amountbox).sendKeys("50");Thread.sleep(2000);
			
			
			
			driver.findElement(beneficiaryOption).click();Thread.sleep(2000);
			driver.findElement(referenceNumBox).sendKeys("AKAK"+random.nextInt(10000,99999));Thread.sleep(2000);
			driver.findElement(cardHolderName).sendKeys("Mr. Ashok"+random.nextInt(10000, 99999));Thread.sleep(2000);
			Thread.sleep(2000);
			driver.findElement(addRow).click();	
			Thread.sleep(4000);
	//..............................Payment Mode : Debit Card..........................
			driver.findElement(modeArrow).click();
			Thread.sleep(1000);
			driver.findElement(debitCard).click();Thread.sleep(5000);
			driver.findElement(amountbox).clear();
			driver.findElement(amountbox).sendKeys("50");Thread.sleep(2000);
			driver.findElement(bankNameBox).click();Thread.sleep(2000);
			driver.findElement(bankOptions).click();Thread.sleep(2000);
			driver.findElement(beneficiaryBox).click();Thread.sleep(2000);
			driver.findElement(beneficiaryOption).click();Thread.sleep(2000);
			driver.findElement(referenceNumBox).sendKeys("AKAK"+random.nextInt(10000,99999));Thread.sleep(2000);
			driver.findElement(cardHolderName).sendKeys("Mr. Ashok"+random.nextInt(10000, 99999));Thread.sleep(2000);
			Thread.sleep(2000);
			driver.findElement(addRow).click();
			Thread.sleep(4000);
	//................................ Remaining amount By Cash Automatically ................................	
				
			By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']");
			driver.findElement(saveBtn).click();
			wait.until(ExpectedConditions.alertIsPresent());
			Thread.sleep(1000);
			Alert alert=driver.switchTo().alert();
			alert.accept();
			Thread.sleep(2000);
			By printPreview=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPrintDetail']");
			wait.until(ExpectedConditions.elementToBeClickable(printPreview));
			driver.findElement(printPreview).click();
			Thread.sleep(4000);
	//.................. Close the print .................
			
			By closePrint=By.xpath("//a[@title='Close']");
			driver.findElement(closePrint).click();
			Thread.sleep(2000);
			System.out.println("Thank you!");
			
	}
	
	
}
