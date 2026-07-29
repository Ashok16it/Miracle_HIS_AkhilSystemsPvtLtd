package pages_Billing.Intimation_Billing_Page;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Update_Status_Page {

	WebDriver driver;

	public Update_Status_Page(WebDriver driver) {
		this.driver = driver;
	}

	public void file_Receiving() throws InterruptedException {
	
		Thread.sleep(2000);
		List<WebElement> updateStatusPatients = driver.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
		int sizeOfList = updateStatusPatients.size();
		System.out.println("Total size of The List: " + sizeOfList);

		for (int i = 0; i <= sizeOfList; i++) {		
			List<WebElement> updateStatusPatients2 = driver
					.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
			updateStatusPatients2.get(0).click();
			Thread.sleep(2000);
			By fileReceive = By.xpath("//span[contains(normalize-space(),'File Received')]");
			driver.findElement(fileReceive).click();
			Thread.sleep(2000);
		}
	}

	public void cancel_File_Received() throws InterruptedException {
         
		Thread.sleep(2000);
		By selectStatusArrow=By.xpath("//a[text()='select']");
		driver.findElement(selectStatusArrow).click();
		Thread.sleep(1000);
		By fileReceiveOption=By.xpath("//li[text()='File Received']");
		driver.findElement(fileReceiveOption).click();
		Thread.sleep(3000);
		
		List<WebElement> updateStatusPatients = driver.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
		int sizeOfList = updateStatusPatients.size();
		System.out.println("Total size of The List: " + sizeOfList);	

		for (int i = 0; i <= sizeOfList; i++) {
		List<WebElement> updateStatusPatients2 = driver.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
			updateStatusPatients2.get(0).click();
			Thread.sleep(2000);
			By cancelFileReceived = By.xpath("//span[text()='Cancel File Received']");
			driver.findElement(cancelFileReceived).click();
			Thread.sleep(2000);
			By canecelReasonBox=By.xpath("//input[contains(@id,'_txtCancelationReasons')]");
			driver.findElement(canecelReasonBox).sendKeys("Hi,Cancellation Is being Done By Automation Testing, By Ashok kr: Please Dont Worry");
			Thread.sleep(2000);
			By updateStatus=By.xpath("//input[contains(@id,'_btnUpdateStatus')]");
			driver.findElement(updateStatus).click();
			Thread.sleep(4000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,25)");
		}		
	}
	
	public void cancel_Pharmacy_Clearance() throws InterruptedException {
		
		Thread.sleep(2000);
		List<WebElement> updateStatusPatients = driver.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
		int sizeOfList = updateStatusPatients.size();
		System.out.println("Total size of The List: " + sizeOfList);

		for (int i = 0; i <= sizeOfList; i++) {	
			List<WebElement> updateStatusPatients2 = driver
					.findElements(By.xpath("//input[contains(@id,'_btnCategory')]"));
			updateStatusPatients2.get(0).click();
			Thread.sleep(2000);
			By cancelPhClear= By.xpath("//span[contains(normalize-space(),'Cancel Pharmacy Clearance')]");
			driver.findElement(cancelPhClear).click();
			Thread.sleep(1000);
			By cancelationReason=By.xpath("//input[contains(@id,'_txtCancelationReasons')]");
			driver.findElement(cancelationReason).sendKeys("This Is Cancelled By Automation Testing.");
			driver.findElement(cancelationReason).sendKeys("By:Mr.Ashok Kr");
			driver.findElement(cancelationReason).sendKeys("Please Don't worry.");
			Thread.sleep(1000);
			By updateStatus=By.xpath("//input[contains(@id,'_btnUpdateStatus')]");
			driver.findElement(updateStatus).click();
			Thread.sleep(3000);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,25)");
			
		}
	}

	
	
	
}


