package pages_Billing;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Advance_Collection_Page {

	WebDriver driver;

	public Advance_Collection_Page(WebDriver driver) {
		this.driver = driver;
	}

	public void fillTheForm() throws InterruptedException {
		Thread.sleep(2000);

		Actions action = new Actions(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		Thread.sleep(3000);
		WebElement arrowRight = driver.findElement(By.xpath("(//a[contains(text(),'&nbsp;')])[2]"));
		action.moveToElement(arrowRight).perform();

		By nextOfAdvanceCollection = By.xpath("//span[contains(normalize-space(),'Invoice Status')]");

		wait.until(ExpectedConditions.visibilityOfElementLocated(nextOfAdvanceCollection));
		Thread.sleep(2000);

		By advanceCollectionHead = By.xpath("//span[text()='Advance Collection']");
		driver.findElement(advanceCollectionHead).click();
		Thread.sleep(2000);
		By binocular = By.xpath("//input[contains(@id,'_ibtnFind')]");
		driver.findElement(binocular).click();
		Thread.sleep(2000);
		driver.switchTo().frame("RadWindow1");
		// WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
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
		Thread.sleep(2000);
		By amountBox = By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtNetAmount']");
		driver.findElement(amountBox).clear();
		driver.findElement(amountBox).sendKeys("8000");
		Thread.sleep(2000);
		By remark = By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemarks']");
		driver.findElement(remark).sendKeys(
				"Hi,This is Ashok Kumar.You are watching the Automation Testing Of Advance Collection.Thank You");
		Thread.sleep(1000);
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
