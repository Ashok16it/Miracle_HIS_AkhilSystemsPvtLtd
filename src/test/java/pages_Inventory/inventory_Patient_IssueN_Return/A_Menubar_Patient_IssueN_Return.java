package pages_Inventory.inventory_Patient_IssueN_Return;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class A_Menubar_Patient_IssueN_Return {

	WebDriver driver;

	public A_Menubar_Patient_IssueN_Return(WebDriver driver) {
		this.driver = driver;
	}	

	By patientIssueN_Return = By.xpath("//span[contains(text(),'Patient Issue/Return')]");

	public void OP_sale() throws InterruptedException {
		Thread.sleep(3000);	
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		WebElement opSale = driver.findElement(By.xpath("//span[contains(text(),'OP Sale')]"));
		opSale.click();
	}

	public void OP_Return() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		By opReturn = By.xpath("(//span[contains(text(),'OP Return')])[1]");
		driver.findElement(opReturn).click();
		Thread.sleep(1000);
	}
	public void OP_Return_Direct() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		By opReturnDirect = By.xpath("//span[contains(text(),'OP Return Direct')]");
		driver.findElement(opReturnDirect).click();
		Thread.sleep(1000);
	}

	public void IPD_Issue() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		By ipdIssue = By.xpath("//span[contains(text(),'IPD Issue')]");
		driver.findElement(ipdIssue).click();
		Thread.sleep(1000);
	}

	public void IPD_Return() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		By ipdReturn = By.xpath("//span[contains(text(),'IPD Return') and contains(@class,'rmText')]");
		driver.findElement(ipdReturn).click();
		Thread.sleep(1000);
	}

	public void emergency_Order() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		By emergencyOrder = By.xpath("//span[contains(text(),'Emergency Order')]");
		driver.findElement(emergencyOrder).click();
		Thread.sleep(1000);
	}

	public void emergency_Return() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(patientIssueN_Return)).perform();
		Thread.sleep(1000);
		By emergencyReturn= By.xpath("//span[contains(text(),'Emergency Return')]");
		driver.findElement(emergencyReturn).click();
		Thread.sleep(1000);
	}
	
	
	
}



















