package pages_Inventory.Z_inventory;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class P_B7_DepartmentRequisition {
    WebDriver driver;
    public P_B7_DepartmentRequisition(WebDriver driver) {
    	this.driver=driver;
    }
    	
    
   public void departmentIndentForm() throws InterruptedException {
	   
	   WebElement toDepartmentBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlToDepartment_Input']"));
	   toDepartmentBox.click();
	   Thread.sleep(1000);
	   List<WebElement> departments=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
	  WebDriverWait waitDR=new WebDriverWait(driver,Duration.ofSeconds(10));
	  // waitDR.until(ExpectedConditions.visibilityOfAllElements(departments));
	   departments.get(2).click();
	   Thread.sleep(3000);
	   
	   WebElement itemBox=driver.findElement(By.xpath("//input[@id='ctl00_ContentPlaceHolder1_cboItem_Input']"));
	   //waitDR.until(ExpectedConditions.elementToBeClickable(itemBox));
	   //itemBox.click();
	   itemBox.sendKeys("dolo");
	   Thread.sleep(3000);	
	   List<WebElement> items=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
	   //waitDR.until(ExpectedConditions.visibilityOfAllElements(items));
	   items.get(0).click();
	   Thread.sleep(2000);
	   
	   By quantityBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtQty']");
	   driver.findElement(quantityBox).sendKeys("40");
	   Thread.sleep(1000);
	   driver.findElement(quantityBox).sendKeys(Keys.ENTER);
	   
	   
	   Thread.sleep(1000);
	   By remarkBox=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_txtItemRemarks']");
	   driver.findElement(remarkBox).sendKeys("Hi This Is Ashok Kr,QA-Automation");
	   Thread.sleep(1000);
	   driver.findElement(remarkBox).sendKeys(Keys.ENTER);
	   
	   Thread.sleep(1000);
	   By addItemBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddItem']");
	   driver.findElement(addItemBtn).click();
	   Thread.sleep(2000);
	   
	   By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	   //waitDR.until(ExpectedConditions.elementToBeClickable(driver.findElement(saveBtn))).click();
	   driver.findElement(saveBtn).click();
   }
}















