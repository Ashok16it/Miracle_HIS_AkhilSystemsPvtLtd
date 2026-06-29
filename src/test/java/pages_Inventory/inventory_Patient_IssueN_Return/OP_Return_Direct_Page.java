package pages_Inventory.inventory_Patient_IssueN_Return;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OP_Return_Direct_Page {

	WebDriver driver;
	public OP_Return_Direct_Page(WebDriver driver) {
		this.driver=driver;
	}
	public void fillTheForm() throws InterruptedException {	
		
		By nameBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtPatientName']");
		driver.findElement(nameBox).sendKeys("Mohan");
		
		By itemNameBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlItemName_Input']");
		driver.findElement(itemNameBox).sendKeys("dolo");	
		//By itemName=By.xpath("//li[contains(normalize-space(),'DOLO 250MG/5ML SYRUP 1X60ML MICRO LABS LTD...')]");
		//driver.findElement(it	emName).click();
		
		List<WebElement> itemNames=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(itemNames.get(2)));
		Thread.sleep(1000);
		itemNames.get(2);
		By batchNumber=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlBatch_Input']");
		driver.findElement(batchNumber).sendKeys("56654");
		
		By returnNumber=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtDocNo']");
		driver.findElement(returnNumber).sendKeys("2");
		
		By rate=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIRate']");
		By mrp=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtIMRP']");
		By expiryDateBox=By.xpath("//span[@id='ctl00_ContentPlaceHolder1_radIExpiryDate_dateInput_display']");
		By remarkBox=By.xpath("//textarea[@id='ctl00_ContentPlaceHolder1_txtRemark']");
		By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
		
		
		
		By addToList=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAdd']");
		driver.findElement(addToList).click();
		
		
		
		
	}
}	


