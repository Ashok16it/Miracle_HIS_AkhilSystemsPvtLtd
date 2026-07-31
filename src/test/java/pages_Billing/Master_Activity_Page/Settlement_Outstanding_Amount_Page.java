package pages_Billing.Master_Activity_Page;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Settlement_Outstanding_Amount_Page {

	WebDriver driver;

	public Settlement_Outstanding_Amount_Page(WebDriver driver) {
		this.driver = driver;
	}

	public void settlementOfOutstanding_Amount() throws InterruptedException {

		Thread.sleep(2000);
		By masterActivityHead = By.xpath("(//a[contains(normalize-space(),'Master Activity')])[2]");
		driver.findElement(masterActivityHead).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));// wait

		By uhidSearch = By.xpath("//input[contains(@id,'_btnFindPatient')]");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(uhidSearch));
		Thread.sleep(2000);
		driver.findElement(uhidSearch).click();
		// ....................................................................................
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindowForNew"));// New Frame
																							// ???????????????????
		Thread.sleep(2000);

		List<WebElement> selectLinks = driver.findElements(By.xpath("//a[text()='Select']"));

		//for (int i = 0; i < selectLinks.size(); i++) {

			// Re-locate elements because the page reloads after going back
			selectLinks = driver.findElements(By.xpath("//a[text()='Select']"));
			selectLinks.get(0).click();

			driver.switchTo().defaultContent();

			// Wait for next page to load
			Thread.sleep(4000);

			// Check if "No Record Found" exists
			//List<WebElement> noRecord = driver.findElements(By.xpath("//*[contains(text(),'No Record Found')]"));

			//if (!noRecord.isEmpty()) {
			//	System.out.println("No record found. Going back...");

				
				//Thread.sleep(2000);
				//driver.findElement(uhidSearch).click();
				//wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindowForNew"));// New Frame
               // Thread.sleep(2000);
				
				//continue; // Go to next Select link	
			//}
      
			//break; // Stop if you found a valid record
		//}

		/*
		 * List<WebElement> selectlinks =
		 * driver.findElements(By.xpath("//a[text()='Select']"));
		 * selectlinks.get(0).click(); driver.switchTo().defaultContent(); // Default
		 * Frame ????????????????????? //
		 * .............................................................................
		 */ 
		 By status =By.xpath("//span[contains(@id,'_lblStatus')]");
		  wait.until(ExpectedConditions.elementToBeClickable(status));
		  Thread.sleep(2000);
		  driver.findElement(status).click();
		 
		Thread.sleep(1000);
		driver.findElement(By.xpath("//span[text()='Settlement']")).click();// Settlement
		// .....................................Settlement(Receipt
		// Page.................................

		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt("RadWindowForNew"));// New Frame????????????????
		Thread.sleep(2000);

		By notesBox = By.xpath("//textarea[contains(@id,'_txtRemarks')]");
		wait.until(ExpectedConditions.elementToBeClickable(notesBox));

		driver.findElement(notesBox).sendKeys("Hi, This is Ashok Kr. Welcome to Automation Tesing");
		By saveReceiptBtn = By.xpath("//input[contains(@id,'_btnSaveReceipt')]");
		driver.findElement(saveReceiptBtn).click();
		wait.until(ExpectedConditions.alertIsPresent());
		Thread.sleep(2000);
		Alert alert = driver.switchTo().alert();
		alert.accept();

		By previewPrint = By.xpath("//input[contains(@id,'_btnPrintRefund')]");
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(previewPrint));
		Thread.sleep(1000);
		driver.findElement(previewPrint).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("(//a[@title='Close'])[1]")).click();// closing Print Preview

	}

}
