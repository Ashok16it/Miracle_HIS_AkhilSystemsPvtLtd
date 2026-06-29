package pages_Inventory.inventory_IssueAndReceipt;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class A_Menubar_IssueN_Receipt {

	
	WebDriver driver;
	public A_Menubar_IssueN_Receipt(WebDriver driver) {
		this.driver=driver;
	}
	
	By issueAndReceipt=By.xpath("//span[contains(text(),'Issue And Receipt')]");
	By departmentIssue=By.xpath("//span[contains(text(),'Department Issue')]");
	By deptIssueFromReqisition=By.xpath("//span[contains(text(),'Dept. Issue From Requisition')]");
	
	public void department_Issue() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(issueAndReceipt)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(departmentIssue).click();
		Thread.sleep(1000);
	}	
	public void department_issue_from_requisition() throws InterruptedException {
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(issueAndReceipt)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(deptIssueFromReqisition).click();
		Thread.sleep(1000);
	}	
	public void department_Return() throws InterruptedException {
		By departmentReturn=By.xpath("//span[contains(normalize-space(),'Department Return')]");
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(issueAndReceipt)).perform();	
		Thread.sleep(1000);
		
		driver.findElement(departmentReturn).click();
		Thread.sleep(1000);
	
}}
