package pages_Inventory.inventory_Requisition_And_Approval;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class PO_Requisition_Page {
 WebDriver driver;
 public PO_Requisition_Page(WebDriver driver) {
	 this.driver=driver;
 }
	
	public void fillUpTheForm() throws InterruptedException {
	
	Thread.sleep(2000);
	By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
	driver.findElement(supplierBox).click();
	Thread.sleep(1000);	
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
	List<WebElement> suppliers=driver.findElements(By.xpath("//li[@class='rcbItem ']"));
	wait.until(ExpectedConditions.visibilityOfAllElements(suppliers.get(2)));
	Thread.sleep(1000);
	suppliers.get(2).click();
	Thread.sleep(1000);
	
	By itemBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_cboItem_Input']");
	driver.findElement(itemBox).click();
	Thread.sleep(500);
	driver.findElement(itemBox).sendKeys("dolo");
	Thread.sleep(5000);
	//List<WebElement> items=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));	
	//items.get(0).click();	
	WebElement item=driver.findElement(By.xpath("//td[contains(normalize-space(),'DOLO 250MG/5ML SYRUP 1X60ML MICRO LABS LTD...')]"));
	wait.until(ExpectedConditions.visibilityOf(item));
	item.click();
	Thread.sleep(1000);		
	
	By remarkBox=By.xpath("//input[@id=	'ctl00_ContentPlaceHolder1_txtRemark']");
	driver.findElement(remarkBox).sendKeys("Hi This is Ashok Kr.");
	
	By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtQty']");
	driver.findElement(quantityBox).sendKeys("30");
	
	By addItemBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddItem']");
	driver.findElement(addItemBtn).click();
	By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(saveBtn)));
	driver.findElement(saveBtn).click();
	Thread.sleep(2000);
	Alert alertP=driver.switchTo().alert();
	alertP.accept();
	
	WebElement savedText=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']"));
	wait.until(ExpectedConditions.invisibilityOf(savedText));
	String savedMessege=savedText.getText();
	System.out.println("PO from Requisition Status"+savedMessege);
	
	SoftAssert softAssertP=new SoftAssert();
	softAssertP.assertTrue(savedMessege.contains("saved"));
	System.out.println("Fonctionality to generate PO from Requisition : Successfull");
	
	By searchBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSearch']");
	driver.findElement(searchBtn).click();
	Thread.sleep(1000);	
	
	By selectLink=By.xpath("(//a[contains(text(),'Select')])[1]");
	driver.findElement(selectLink).click();
	
	By postBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnPost']");
	wait.until(ExpectedConditions.elementToBeClickable(savedText)).click();
	
	String textt=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
	System.out.println("Sataus:"+textt);
	softAssertP.assertTrue(textt.contains("Posted"));
	
}}
