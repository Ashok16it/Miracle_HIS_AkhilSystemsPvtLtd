package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class P_B7_PO_Requisition {
WebDriver driver;
public P_B7_PO_Requisition(WebDriver driver) {
	this.driver=driver;
}

public void poIndentForm() throws InterruptedException {
	Thread.sleep(2000);
	By supplierBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlSupplier_Input']");
	driver.findElement(supplierBox).click();
	Thread.sleep(1000);	
	List<WebElement> suppliers=driver.findElements(By.xpath("//li[@class='rcbItem ']"));
	suppliers.get(2).click();
	
	By itemBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_cboItem_Input']");
	driver.findElement(itemBox).click();
	driver.findElement(itemBox).sendKeys("dolo");
	List<WebElement> items=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(15));
	wait1.until(ExpectedConditions.elementToBeClickable(items.get(2)));
	items.get(2).clear();
	
	By remarkBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtRemark']");
	driver.findElement(remarkBox).sendKeys("Hi This is Ashok Kr.");
	
	By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtQty']");
	driver.findElement(quantityBox).sendKeys("30");
	
	By addItemBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddItem']");
	driver.findElement(addItemBtn).click();
	By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	wait1.until(ExpectedConditions.elementToBeClickable(driver.findElement(saveBtn)));
	driver.findElement(saveBtn).click();
	Thread.sleep(2000);
	Alert alertP=driver.switchTo().alert();
	alertP.accept();
	
	WebElement savedText=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']"));
	wait1.until(ExpectedConditions.invisibilityOf(savedText));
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
	wait1.until(ExpectedConditions.elementToBeClickable(savedText)).click();
	
	String textt=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
	System.out.println("Sataus:"+textt);
	softAssertP.assertTrue(textt.contains("Posted"));
	
}

}
