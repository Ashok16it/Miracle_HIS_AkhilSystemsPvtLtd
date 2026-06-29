package pages_Inventory.inventory_IssueAndReceipt;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;

public class DepartmentIssue_Page {
  WebDriver driver;
  public DepartmentIssue_Page(WebDriver driver) {
	  this.driver=driver;
  }
  public void fillTheForm() throws InterruptedException {
  By departmentTo=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_ddlDepartmentto_Input']");
   driver.findElement(departmentTo).click();
   Thread.sleep(1000);
   List<WebElement> departments=driver.findElements(By.xpath("//li[contains(@class,'rcbItem')]"));
   departments.get(2).click();
   Thread.sleep(1000);
   
   By addnewItemBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnAddNewItem']");
   driver.findElement(addnewItemBtn).click();
   Thread.sleep(1000);
   
//..........................................................................
   driver.switchTo().frame("RadWindow1");
	 By brandBox=By.xpath("//input[@id='ddlBrand_Input']");
	 driver.findElement(brandBox).click();
	 Thread.sleep(500);
	 driver.findElement(brandBox).sendKeys("dolo");
	 Thread.sleep(4000);
	 List<WebElement> brands=driver.findElements(By.xpath("//li[contains(@class,'rcbItem  rcbTemplate')]"));
	 brands.get(0).click();
	 Thread.sleep(1000);
	 
	 By quantityBox=By.xpath("//input[@id='gvService_ctl02_txtQty']");
	 driver.findElement(quantityBox).sendKeys("10");
	 Thread.sleep(1000);
	 
	 By addToBasket=By.xpath("//input[@id='btnSaveData']");
	 driver.findElement(addToBasket).click();
	 Thread.sleep(1000);
	 
	 By proceedBtn=By.xpath("//input[@id='btnCloseW']");
	 driver.findElement(proceedBtn).click();
	 Thread.sleep(3000);
	 
	 driver.switchTo().defaultContent();
	 By saveBtn=By.xpath("//input[@id='ctl00_ContentPlaceHolder1_btnSaveData']");
	 driver.findElement(saveBtn).click();
	 Thread.sleep(2000);
	 
	 String savedText=driver.findElement(By.xpath("//span[@id='ctl00_ContentPlaceHolder1_lblMessage']")).getText();
	 System.out.println("Department Issues Status:"+savedText);
	Thread.sleep(1000);
	SoftAssert softAssert=new SoftAssert();
	softAssert.assertTrue(savedText.contains("Saved"));
	
	 System.out.println("Thank you: Department Issue saved successfully");
	 
	
   
  
}
}