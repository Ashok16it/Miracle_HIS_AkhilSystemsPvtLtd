package pages_Inventory.Z_inventory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class PA11_IssuesAndReceipt {

	public WebDriver driver;
	
	public PA11_IssuesAndReceipt(WebDriver driver) {
		this.driver=driver;
	}
	By issuesAndReceipt=By.xpath("//span[contains(text(),'Issue And Receipt')]");
	By departmentReturn=By.xpath("//span[contains(text(),'Department Return')]");
	
	public void selectDepartmentReturn() throws InterruptedException {
		Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(issuesAndReceipt)).perform();	
		Thread.sleep(1000);
		driver.findElement(departmentReturn).click();
	}	
	
	public void selectDepartmentIssue() throws InterruptedException {
		Thread.sleep(2000);
		Actions action=new Actions(driver);
		action.moveToElement(driver.findElement(issuesAndReceipt)).perform();	
		Thread.sleep(1000);
		By departmentIssuelink=By.xpath("//span[contains(text(),'Department Issue')]");
		driver.findElement(departmentIssuelink).click();
	}
	
}
