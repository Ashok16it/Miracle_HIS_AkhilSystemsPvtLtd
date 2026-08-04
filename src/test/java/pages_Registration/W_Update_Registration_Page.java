package pages_Registration;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class W_Update_Registration_Page {
	WebDriver driver;
		
	public W_Update_Registration_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void updateRegistration() throws InterruptedException {
		Thread.sleep(2000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));	
		By demographic=By.xpath("//span[text()='Demographics']");		
		driver.findElement(demographic).click();
			
		Thread.sleep(3000);	
		By UHIDLink=By.xpath("//a[contains(@id,'_lbtnSearchPatient')]");
		driver.findElement(UHIDLink).click();
		Thread.sleep(3000);
	
		driver.switchTo().frame("RadWindowForNew");// Frame 1.	
		By selectLink = By.xpath("(//a[contains(normalize-space(),'Select')])[1]");
		driver.findElement(selectLink).click();
		driver.switchTo().defaultContent(); // Default Frame
			
		//waiting untill patient information is fully loaded..........................

		wait.until(driver ->
		    !driver.findElement(By.xpath("//input[contains(@id,'_txtFname')]")).getAttribute("value").isBlank());
          
		Thread.sleep(1000);
		
		By addressBox=By.xpath("//textarea[contains(@id,'_txtLAddress1')]");
		driver.findElement(addressBox).clear();
		Thread.sleep(1000);
		driver.findElement(addressBox).sendKeys("Hi,The address is being Updated By Automation Testing.");
		Thread.sleep(1000);
			
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);"); // Scroll down to Bottom
		Thread.sleep(2000);
		WebElement editReason=driver.findElement(By.xpath("//textarea[contains(@id,'_txteditreason')]"));
		js.executeScript("arguments[0].scrollIntoView(true);", editReason);
			
		editReason.sendKeys("Address needs to be updated ");	
		Thread.sleep(1000);	
		js.executeScript("window.scrollTo(0, 0);");//  Scroll up To The Top.
		Thread.sleep(2000);
		By updateBtn=By.xpath("(//input[contains(@id,'_btnSave')])[1]");
		driver.findElement(updateBtn).click();
		Thread.sleep(3000);
		
		SoftAssert softAssert=new SoftAssert();
		WebElement message=driver.findElement(By.xpath("//span[contains(@id,'_lblMessage')]"));
		softAssert.assertTrue(message.getText().contains("Updated successfully."));
		System.out.println("Registration Form Updated Successfully");
		
		driver.findElement(By.xpath("//input[@value='Print']")).click();// Print
		Thread.sleep(6000);
		driver.findElement(By.xpath("//a[@title='Close']")).click();// Close Print.
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Cancel']")).click();// Cancel POpUP
		
	}

}
