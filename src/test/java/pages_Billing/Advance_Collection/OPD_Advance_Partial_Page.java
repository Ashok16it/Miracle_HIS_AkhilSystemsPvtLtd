package pages_Billing.Advance_Collection;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OPD_Advance_Partial_Page {

	WebDriver driver;

	public OPD_Advance_Partial_Page(WebDriver driver) {
		this.driver = driver;
	}

	public void advanceThroughDifferentMode() throws InterruptedException {

		Thread.sleep(2000);
		By advanceCollectionHead = By.xpath("(//a[contains(normalize-space(),'Advance Collection')])[2]");
		driver.findElement(advanceCollectionHead).click();
		Thread.sleep(2000);
		By binocular = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ibtnFind']");
		driver.findElement(binocular).click();
		Thread.sleep(2000);
		driver.switchTo().frame("RadWindow1");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		By selectLink = By.xpath("(//a[contains(normalize-space(),'Select')])[1]");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(selectLink));
		Thread.sleep(1000);
		driver.findElement(selectLink).click();
		driver.switchTo().defaultContent();
		Thread.sleep(4000);
		By advHeadArrow = By.xpath("//a[@id='ctl00_ContentPlaceHolder1_ddlAdvanceHead_Arrow']");
		driver.findElement(advHeadArrow).click();
		Thread.sleep(1000);
		By opdAdvanceCollection = By.xpath("//li[contains(normalize-space(),'OPD Advance Collection')]");
		driver.findElement(opdAdvanceCollection).click();
		Thread.sleep(3000);
		By amountAdvance = By.xpath("//input[contains(@id,'_txtNetAmount')]");
		driver.findElement(amountAdvance).clear();
		Thread.sleep(1000);
		driver.findElement(amountAdvance).sendKeys("500");
		Thread.sleep(4000);
		By remark = By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemarks']");
		driver.findElement(remark).sendKeys(
				"Hi,This is Ashok Kumar.You are watching the Automation Testing Of Advance Collection.Thank You");
		Thread.sleep(2000);

		// ......................First Mode Of Payment : Online Mode............

		for (int i = 4; i <= 8; i += 2) {

			// .................. Mode Of Payment
			String xpathArrow = "//select[contains(@id,'" + i + "_ddlMode')]";
			WebElement modeArrow = driver.findElement(By.xpath(xpathArrow));
            modeArrow.click();
            Thread.sleep(2000);
			Select select = new Select(modeArrow);	
					select.selectByIndex(i+1);	
					Thread.sleep(4000);
			// ................................... Amount.................

			String xpathAmount = "//input[contains(@id,'" + i + "_txtAmount')]";
			WebElement amount = driver.findElement(By.xpath(xpathAmount));
			Thread.sleep(2000);
			amount.clear();
			Thread.sleep(1000);
			amount.sendKeys(String.valueOf(i * 25));	
			Thread.sleep(2000);

			// ...................Bank Name.................................

			String xpathBankName = "//select[contains(@id,'" + i + "_ddlBankName')]";
			WebElement Bank = driver.findElement(By.xpath(xpathBankName));
            Bank.click();
            Thread.sleep(1000);
			Select selectBank = new Select(Bank);	
			selectBank.selectByIndex(1);
			Thread.sleep(3000);
			// ...........Beneficiary Name................................

			String xpathBeneficiary = "//select[contains(@id,'" + i + "_ddlClientBankName')]";
			WebElement Beneficiary = driver.findElement(By.xpath(xpathBeneficiary));
            Beneficiary.click();
            Thread.sleep(1000);
			Select selectBeneficiary = new Select(Beneficiary);
			selectBank.selectByIndex(1);
			Thread.sleep(2000);
			// ................ Reference Name.......................................
			String xpathReference = "//input[contains(@id,'" + i + "_txtChequeNo')]";
			WebElement reference = driver.findElement(By.xpath(xpathReference));
			Random random = new Random();
			reference.sendKeys("AkAk" + random.nextInt(11111, 99999));
			Thread.sleep(2000);	

			// ........... Card Holder....................

			String xpathCardHolder = "//input[contains(@id,'" + i + "_txtDescription')]";
			WebElement cardHolder = driver.findElement(By.xpath(xpathCardHolder));
			cardHolder.sendKeys("Mr. Ashok " + random.nextInt(11111, 99999));
			Thread.sleep(2000);
			// ......................Add Row...............
			By addRow = By.xpath("//a[contains(@id,'_lnkAddRow')]");
			driver.findElement(addRow).click();
			Thread.sleep(4000);

		}

		Thread.sleep(4000);

		// ................................ Remaining amount By Cash Automatically...........

		By saveBtn = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSave']");
		driver.findElement(saveBtn).click();
		wait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(1000);	
		Alert alert = driver.switchTo().alert();
		alert.accept();
		Thread.sleep(2000);
		By printPreview = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPrintDetail']");
		wait.until(ExpectedConditions.elementToBeClickable(printPreview));
		driver.findElement(printPreview).click();
		Thread.sleep(4000);
		// .................. Close the print .................

		By closePrint = By.xpath("//a[@title='Close']");
		driver.findElement(closePrint).click();
		Thread.sleep(2000);
		System.out.println("Thank you!");

	}

}
