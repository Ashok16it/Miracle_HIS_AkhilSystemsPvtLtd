package pages_Inventory.inventory_Requisition_And_Approval;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class A_Menubar_RequistionAndApproval {

    WebDriver driver;
	public A_Menubar_RequistionAndApproval(WebDriver driver) {
		this.driver = driver;
	}

	By requisitionAndApproval = By.xpath("//span[contains(text(),'Requisition And Approval')]");

	public void PO_Requisition() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement poRequisition = driver.findElement(By.xpath("(//span[contains(text(),'PO Requisition')])[2]"));
		poRequisition.click();	
	}	
	
	public void PO_Requisition_ROL() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement poRequisitionROL = driver.findElement(By.xpath("//span[contains(text(),'PO Requisition- ROL')]"));
		poRequisitionROL.click();
	}

	public void PO_Requisition_Status() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement poRequisitionStatus = driver
				.findElement(By.xpath("//span[contains(text(),'PO Requisition Status')]"));
		poRequisitionStatus.click();
	}

	public void Dept_Requisition_To_Purchase_Req() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement depttReToPurReq = driver
				.findElement(By.xpath("//span[contains(text(),'Dept Req. to Purchase Req.')]"));
		depttReToPurReq.click();

	}

	public void Dept_Requisition_ROL() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement deptRequisitionROL = driver
				.findElement(By.xpath("//span[contains(text(),'Dept Requisition- ROL')]"));
		deptRequisitionROL.click();

	}

	public void Dept_Requisition() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement deptRequisition = driver.findElement(By.xpath("(//span[contains(text(),'Dept Requisition')])[2]"));
		deptRequisition.click();
	}

	public void Dept_Requisition_Status() throws InterruptedException {
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(requisitionAndApproval)).perform();
		Thread.sleep(1000);
		WebElement deptRequisitionStatus = driver
				.findElement(By.xpath("//span[contains(text(),'Dept Requisition Status')]"));
		deptRequisitionStatus.click();
		Thread.sleep(2000);
	}
	
	
	
	
	
	
	
	
}
